package br.edu.infnet.fundamentos;

import java.util.Random;
import java.util.Scanner;

public class Esquecidos {

    public static void main(String[] args) {



        Random random = new Random();

        int numero = random.nextInt();

        System.out.print("Digite um número entre 1 e 100:");
        int tentativa = 

        System.out.printf("Número sorteado entre %d e %d = %d\n", VALOR_MINIMO, VALOR_MAXIMO, numero);

        Scanner in = new Scanner(System.in);

        /*System.out.print("Informe seu nome: \n");
        String nome = in.nextLine();
        while(nome.isBlank()) {
            System.out.print("Informe seu nome: \n");
            nome = in.nextLine();
        }*/

        String nome;
        do {
            System.out.print("Informe seu nome: \n");
            nome = in.nextLine();
        } while(nome.isBlank());

        System.out.printf("Nome: [%s]\n", nome);

        in.close();

        Scanner sc = new Scanner(System.in);

        final double NOTA_APROVACAO = 7;

        double notaAluno = 6;

        if(notaAluno > NOTA_APROVACAO) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }

        notaAluno = 7;

        if(notaAluno > NOTA_APROVACAO) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }

        sc.close();
    }
}
