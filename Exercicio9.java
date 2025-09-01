/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio9;

/**
 *
 * @author yvand
 */
import java.util.Scanner;
import java.time.Year; // Para pegar o ano atual automaticamente

public class Exercicio9 {

    // Classe interna Pessoa
    static class Pessoa {
        private int anoNascimento;

        public Pessoa(int anoNascimento) {
            this.anoNascimento = anoNascimento;
        }

        // Calcula a idade da pessoa
        public int calcularIdade() {
            int anoAtual = Year.now().getValue(); // Pega o ano atual
            return anoAtual - anoNascimento;
        }

        // Verifica se a pessoa pode votar (16 anos ou mais)
        public boolean podeVotar() {
            return calcularIdade() >= 16;
        }

        // Verifica se a pessoa pode tirar CNH (18 anos ou mais)
        public boolean podeTirarCNH() {
            return calcularIdade() >= 18;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = sc.nextInt();

        Pessoa pessoa = new Pessoa(anoNascimento);
        int idade = pessoa.calcularIdade();

        System.out.println("Idade: " + idade + " anos");

        if (pessoa.podeVotar()) {
            System.out.println("A pessoa já pode votar.");
        } else {
            System.out.println("A pessoa ainda não pode votar.");
        }

        if (pessoa.podeTirarCNH()) {
            System.out.println("A pessoa já pode tirar a Carteira de Habilitação.");
        } else {
            System.out.println("A pessoa ainda não pode tirar a Carteira de Habilitação.");
        }

        sc.close();
    }
}
