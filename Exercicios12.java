/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicios12;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicios12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int voto;
        int totalVotos = 0;
        int votosMix1 = 0;
        int votosMix2 = 0;
        int votosMix3 = 0;

        System.out.println("Pesquisa de Satisfação - Sucos Mix");

        do {
            System.out.println("\nOpções:");
            System.out.println("1 - Mix 1");
            System.out.println("2 - Mix 2");
            System.out.println("3 - Mix 3");
            System.out.println("0 - Finalizar pesquisa");
            System.out.print("Digite sua opção: ");
            voto = sc.nextInt();

            switch (voto) {
                case 1:
                    votosMix1++;
                    totalVotos++;
                    break;
                case 2:
                    votosMix2++;
                    totalVotos++;
                    break;
                case 3:
                    votosMix3++;
                    totalVotos++;
                    break;
                case 0:
                    System.out.println("Pesquisa finalizada.");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }

        } while (voto != 0);

        if (totalVotos == 0) {
            System.out.println("Nenhum voto registrado.");
        } else {
            System.out.printf("\nPorcentagem de votos:\n");
            System.out.printf("Mix 1: %.2f%%\n", (votosMix1 * 100.0) / totalVotos);
            System.out.printf("Mix 2: %.2f%%\n", (votosMix2 * 100.0) / totalVotos);
            System.out.printf("Mix 3: %.2f%%\n", (votosMix3 * 100.0) / totalVotos);
        }

        sc.close();
    }
}
