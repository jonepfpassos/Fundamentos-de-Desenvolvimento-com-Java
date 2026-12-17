package br.edu.infnet.fundamentos;

import java.util.Scanner;

public class PrimeiroScanner {
	public static void main(String[] args){

		Scanner sc = new Scanner(System.in); //new instancia um objeto
		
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

		System.out.println("Maravilha!!! Bom te receber, " + nome + "!");

		sc.close();
	}
}	
