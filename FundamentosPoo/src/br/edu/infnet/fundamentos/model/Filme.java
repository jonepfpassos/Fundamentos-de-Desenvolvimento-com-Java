package br.edu.infnet.fundamentos.model;

public class Filme {

    private String titulo;
    private int ano;
    private double avaliacao;

    public void impressao(){
        System.out.printf("[%s] lançado em %d teve avalicação %.2f!!!%n", titulo, ano, avaliacao);

        double notaEmEstrelas = calcularNotaEmEstrelas();

        System.out.println("Estrelas: " + notaEmEstrelas);
    }

    public void exibirResumo() {

        double nota = calcularNotaEmEstrelas();
        System.out.println(titulo + " (" + ano + ") estrelas >>>> " + nota);
    }

    public void avaliar(double avaliacao) {
        if(avaliacao >= 0 && avaliacao <= 10) {
            this.avaliacao = avaliacao;
        } else {
            System.err.println("[Deu ruim!!!]");
            return;
        }
    }

    private double calcularNotaEmEstrelas() {
        return avaliacao / 2;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    //set: atribuição - recebe um parâmetro e não tem retorno
    //get: recuperação - não tem parâmetro e tem retorno
    //String título

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    String getTitulo() {
        return titulo;
    }
}
