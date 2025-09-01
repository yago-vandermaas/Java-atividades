/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicios11;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicios11 {

    // Classe interna Mercadoria
    static class Mercadoria {
        private double preco;
        private char codigo;

        public Mercadoria(double preco, char codigo) {
            this.preco = preco;
            this.codigo = Character.toLowerCase(codigo); // padroniza para minúsculo
        }

        public double getPreco() {
            return preco;
        }

        public char getCodigo() {
            return codigo;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double totalCesta = 0;
        double totalLimpeza = 0;
        double totalAlimentacao = 0;
        double totalHigiene = 0;

        System.out.println("Digite o preço e o código de 20 mercadorias:");

        for (int i = 1; i <= 20; i++) {
            System.out.printf("\nMercadoria %d\n", i);

            System.out.print("Preço: R$ ");
            double preco = sc.nextDouble();

            System.out.print("Código (l/L - limpeza, a/A - alimentação, h/H - higiene): ");
            char codigo = sc.next().charAt(0);

            Mercadoria mercadoria = new Mercadoria(preco, codigo);

            totalCesta += mercadoria.getPreco();

            // Soma o preço de acordo com o código
            switch (mercadoria.getCodigo()) {
                case 'l':
                    totalLimpeza += mercadoria.getPreco();
                    break;
                case 'a':
                    totalAlimentacao += mercadoria.getPreco();
                    break;
                case 'h':
                    totalHigiene += mercadoria.getPreco();
                    break;
                default:
                    System.out.println("Código inválido, mercadoria ignorada nas categorias.");
            }
        }

        System.out.println("\n--- Resultado ---");
        System.out.printf("Preço total da cesta básica: R$ %.2f\n", totalCesta);
        System.out.printf("Total em Limpeza: R$ %.2f\n", totalLimpeza);
        System.out.printf("Total em Alimentação: R$ %.2f\n", totalAlimentacao);
        System.out.printf("Total em Higiene: R$ %.2f\n", totalHigiene);

        sc.close();
    }
}
