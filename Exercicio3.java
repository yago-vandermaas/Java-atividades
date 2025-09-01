/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio3;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada
        System.out.print("Digite a altura (em metros): ");
        double altura = sc.nextDouble();

        System.out.print("Digite o sexo (M/F): ");
        char sexo = sc.next().toUpperCase().charAt(0); // pega a primeira letra e coloca em maiúsculo

        // Processamento
        double pesoIdeal;

        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido. Digite apenas M ou F.");
            sc.close();
            return; // encerra o programa se digitou errado
        }

        // Saída
        System.out.println("\n--- Resultado ---");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Sexo: " + sexo);
        System.out.println("Peso ideal: " + pesoIdeal + " kg");

        sc.close();
    }
}
