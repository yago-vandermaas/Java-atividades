/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicios14;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicios14 {

    // Classe interna Funcionario
    static class Funcionario {
        private double salario;

        public Funcionario(double salario) {
            this.salario = salario;
        }

        // Calcula o desconto com base nas faixas salariais
        public double calcularDesconto() {
            if (salario < 1000) {
                return salario * 0.05; // 5%
            } else if (salario <= 2000) {
                return salario * 0.10; // 10%
            } else {
                return salario * 0.15; // 15%
            }
        }

        public double salarioLiquido() {
            return salario - calcularDesconto();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário do funcionário: R$ ");
        double salario = sc.nextDouble();

        Funcionario funcionario = new Funcionario(salario);

        double desconto = funcionario.calcularDesconto();
        double salarioLiquido = funcionario.salarioLiquido();

        System.out.printf("Desconto aplicado: R$ %.2f\n", desconto);
        System.out.printf("Salário líquido: R$ %.2f\n", salarioLiquido);

        sc.close();
    }
}
