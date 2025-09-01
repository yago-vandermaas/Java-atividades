/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio4;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[3];
        double soma = 0;

        // Entrada
        for (int i = 0; i < 3; i++) {
            System.out.print("Digite a nota " + (i + 1) + " (0 a 10): ");
            double nota = sc.nextDouble();

            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                i--; // volta para repetir a mesma nota
                continue;
            }

            notas[i] = nota;
            soma += nota;
        }

        // Processamento
        double media = soma / 3.0;

        // Saída
        System.out.println("\n--- Resultado ---");
        System.out.println("Média final: " + media);

        if (media > 7.0) {
            System.out.println("Aluno aprovado ✅");
        } else if (media >= 4.0) {
            double falta = 7.0 - media;
            System.out.printf("Aluno em recuperação ⚠️ - falta %.2f pontos para passar.%n", falta);
        } else {
            System.out.println("Aluno reprovado ❌");
        }

        sc.close();
    }
}
