package br.edu.infnet.fundamentos;

public class Filme {

    String titulo;
    int ano;
    double avaliacao;

    void impressao(){
        System.out.printf("[%s] lançado em %d teve avalicação %.2f!!!%n", titulo, ano, avaliacao);
    }

}
