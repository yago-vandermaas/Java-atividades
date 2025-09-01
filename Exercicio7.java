/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio7;

/**
 *
 * @author yvand
 */
import java.util.Scanner;

public class Exercicio7 {

    // Classe interna Pessoa
    static class Pessoa {
        private String sexo;
        private int idade;

        public Pessoa(String sexo, int idade) {
            this.sexo = sexo.toLowerCase(); // padroniza para minúsculo
            this.idade = idade;
        }

        public boolean atingiuMaioridade() {
            if (sexo.equals("masculino")) {
                return idade >= 18;
            } else if (sexo.equals("feminino")) {
                return idade >= 21;
            } else {
                // Se o sexo não for reconhecido, podemos considerar menoridade
                return false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o sexo (masculino/feminino): ");
        String sexo = sc.nextLine();

        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();

        Pessoa pessoa = new Pessoa(sexo, idade);

        if (pessoa.atingiuMaioridade()) {
            System.out.println("A pessoa já atingiu a maioridade.");
        } else {
            System.out.println("A pessoa ainda não atingiu a maioridade.");
        }

        sc.close();
    }
}
