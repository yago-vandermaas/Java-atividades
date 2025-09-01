/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicios13;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicios13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double somaTemperaturas = 0;
        int diasRegistrados = 0;

        System.out.println("Digite a temperatura diária durante o verão capixaba (15 dias).");
        System.out.println("Temperaturas válidas: acima de 28°C.");

        while (diasRegistrados < 15) {
            System.out.printf("Dia %d: ", diasRegistrados + 1);
            double temp = sc.nextDouble();

            if (temp <= 28) {
                System.out.println("Temperatura inválida! Deve ser maior que 28°C. Tente novamente.");
            } else {
                somaTemperaturas += temp;
                diasRegistrados++;
            }
        }

        double media = somaTemperaturas / 15;
        System.out.printf("\nA temperatura média do verão capixaba é: %.2f°C\n", media);

        sc.close();
    }
}
