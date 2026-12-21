package br.edu.infnet.fundamentos;

public class PerfilFormatado {
	
	public static void main(String[] args) {

        Profissional profissional = new Profissional();

        profissional.nome = "Jone Peterson";
		profissional.profissao = "Programador";
		profissional.idade = 26;
		profissional.estado = "Rio Grande do Sul";
		profissional.altura = 1.67;
		profissional.aluno = false;
		profissional.cidade = "Capão da Canoa";
		profissional.salario = 99.00;
		profissional.empresa = "Infnet";

		profissional.imprimir();
		
	}
}