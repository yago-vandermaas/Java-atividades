/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio5;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada
        System.out.print("Digite o valor da hora-aula (R$): ");
        double valorHora = sc.nextDouble();

        System.out.print("Digite o número de aulas ministradas: ");
        int numAulas = sc.nextInt();

        System.out.print("Digite o percentual de desconto do INSS (%): ");
        double descontoINSS = sc.nextDouble();

        // Processamento
        double salarioBruto = valorHora * numAulas;
        double valorDesconto = salarioBruto * (descontoINSS / 100.0);
        double salarioLiquido = salarioBruto - valorDesconto;

        // Saída
        System.out.println("\n--- Resultado ---");
        System.out.printf("Salário bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Desconto INSS (%.2f%%): R$ %.2f%n", descontoINSS, valorDesconto);
        System.out.printf("Salário líquido: R$ %.2f%n", salarioLiquido);

        sc.close();
    }
}
