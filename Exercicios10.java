/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicios10;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicios10 {

    // Classe interna para gerenciar o grupo de pessoas
    static class GrupoPessoas {
        private int faixaA = 0;
        private int faixaB = 0;
        private int faixaC = 0;
        private int faixaD = 0;
        private int faixaE = 0;
        private int total = 0;

        // Método para adicionar uma idade ao grupo
        public void adicionarIdade(int idade) {
            if (idade <= 0) return; // Idade <=0 não é considerada

            total++;

            if (idade >= 1 && idade <= 15) {
                faixaA++;
            } else if (idade >= 16 && idade <= 30) {
                faixaB++;
            } else if (idade >= 31 && idade <= 45) {
                faixaC++;
            } else if (idade >= 46 && idade <= 60) {
                faixaD++;
            } else { // idade >= 61
                faixaE++;
            }
        }

        // Método para calcular e imprimir as porcentagens
        public void mostrarPorcentagens() {
            if (total == 0) {
                System.out.println("Nenhuma idade foi informada.");
                return;
            }

            System.out.printf("Faixa A (1-15 anos): %.2f%%\n", (faixaA * 100.0) / total);
            System.out.printf("Faixa B (16-30 anos): %.2f%%\n", (faixaB * 100.0) / total);
            System.out.printf("Faixa C (31-45 anos): %.2f%%\n", (faixaC * 100.0) / total);
            System.out.printf("Faixa D (46-60 anos): %.2f%%\n", (faixaD * 100.0) / total);
            System.out.printf("Faixa E (61+ anos): %.2f%%\n", (faixaE * 100.0) / total);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GrupoPessoas grupo = new GrupoPessoas();

        System.out.println("Digite as idades das pessoas (idade <= 0 para encerrar):");

        while (true) {
            System.out.print("Idade: ");
            int idade = sc.nextInt();

            if (idade <= 0) {
                break;
            }

            grupo.adicionarIdade(idade);
        }

        System.out.println("\nPorcentagem de pessoas por faixa etária:");
        grupo.mostrarPorcentagens();

        sc.close();
    }
}
