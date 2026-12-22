package br.edu.infnet.fundamentos.testes;

import br.edu.infnet.fundamentos.model.Aluno;

import java.util.Scanner;

public class PrimeiroScanner {
	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);
		String nome = null;
		boolean nomeVazio = false;

		do {
			System.out.print("Digite o seu nome: ");
			nome = sc.nextLine();
			
			nomeVazio = nome.isBlank();

			if (nomeVazio) {
				System.out.println("o nome não pode ficar vazio!");
			}
			
		} while (nomeVazio);

        int idade = 0;

        new Aluno().imprimir(nome);

		sc.close();
	}
}	
