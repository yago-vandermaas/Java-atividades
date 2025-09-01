/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio6;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio6 {

    // Classe interna Produto
    static class Produto {
        private double valorCompra;

        public Produto(double valorCompra) {
            this.valorCompra = valorCompra;
        }

        public double calcularValorVenda() {
            double lucro;
            if (valorCompra < 20.0) {
                lucro = 0.45; // 45% de lucro
            } else {
                lucro = 0.30; // 30% de lucro
            }
            return valorCompra * (1 + lucro);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de compra do produto: R$ ");
        double valorCompra = sc.nextDouble();

        Produto produto = new Produto(valorCompra);
        double valorVenda = produto.calcularValorVenda();

        System.out.printf("O valor de venda do produto é: R$ %.2f\n", valorVenda);

        sc.close();
    }
}
