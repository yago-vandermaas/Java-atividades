/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadepoo;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Atividadepoo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int contador = 0;
        double maisGordo = Double.NEGATIVE_INFINITY; // menor valor possível
        double maisMagro = Double.POSITIVE_INFINITY; // maior valor possível

        while (true) {
            System.out.print("Digite o peso do boi (0 para encerrar): ");
            double peso = sc.nextDouble();

            if (peso == 0) {
                break; // encerra quando digita 0
            }

            soma += peso;
            contador++;

            if (peso > maisGordo) {
                maisGordo = peso;
            }

            if (peso < maisMagro) {
                maisMagro = peso;
            }
        }

        if (contador > 0) {
            double media = soma / contador;
            System.out.println("\n--- Resultado ---");
            System.out.println("Peso médio do rebanho: " + media + " kg");
            System.out.println("Boi mais gordo: " + maisGordo + " kg");
            System.out.println("Boi mais magro: " + maisMagro + " kg");
        } else {
            System.out.println("Nenhum boi foi registrado.");
        }

        sc.close();
    }
}
