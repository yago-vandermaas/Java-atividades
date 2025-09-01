/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio8;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio8 {

    // Classe interna Operacao para realizar cálculos
    static class Operacao {
        private double valor1;
        private double valor2;

        public Operacao(double valor1, double valor2) {
            this.valor1 = valor1;
            this.valor2 = valor2;
        }

        public double adicionar() {
            return valor1 + valor2;
        }

        public double subtrair() {
            return valor1 - valor2;
        }

        public double multiplicar() {
            return valor1 * valor2;
        }

        public double dividir() {
            if (valor2 != 0) {
                return valor1 / valor2;
            } else {
                System.out.println("Erro: Divisão por zero!");
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            // Mostra o menu
            System.out.println("\n--- Menu ---");
            System.out.println("[1] – Adição");
            System.out.println("[2] – Subtração");
            System.out.println("[3] – Multiplicação");
            System.out.println("[4] – Divisão");
            System.out.println("[5] – Finalizar");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 4) {
                // Solicita os valores para cálculo
                System.out.print("Digite o primeiro valor: ");
                double valor1 = sc.nextDouble();
                System.out.print("Digite o segundo valor: ");
                double valor2 = sc.nextDouble();

                Operacao operacao = new Operacao(valor1, valor2);
                double resultado = 0;

                switch (opcao) {
                    case 1:
                        resultado = operacao.adicionar();
                        System.out.println("Resultado da adição: " + resultado);
                        break;
                    case 2:
                        resultado = operacao.subtrair();
                        System.out.println("Resultado da subtração: " + resultado);
                        break;
                    case 3:
                        resultado = operacao.multiplicar();
                        System.out.println("Resultado da multiplicação: " + resultado);
                        break;
                    case 4:
                        resultado = operacao.dividir();
                        if (valor2 != 0) {
                            System.out.println("Resultado da divisão: " + resultado);
                        }
                        break;
                }
            } else if (opcao == 5) {
                System.out.println("Programa finalizado.");
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 5);

        sc.close();
    }
}
