/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio2;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o tempo gasto na viagem (em horas): ");
        double tempo = sc.nextDouble();

        System.out.print("Digite a velocidade média (em km/h): ");
        double velocidade = sc.nextDouble();

        // Processamento
        double distancia = tempo * velocidade; // fórmula da Física: S = V * T
        double consumo = distancia / 12.0;     // considerando 12 km/l

        // Saída
        System.out.println("\n--- Resultado ---");
        System.out.println("Velocidade média: " + velocidade + " km/h");
        System.out.println("Tempo gasto: " + tempo + " h");
        System.out.println("Distância percorrida: " + distancia + " km");
        System.out.println("Consumo estimado: " + consumo + " litros");

        sc.close();
    }
}
