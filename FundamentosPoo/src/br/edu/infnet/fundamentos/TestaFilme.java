package br.edu.infnet.fundamentos;

public class TestaFilme {
    public static void main(String[] args){

        Filme filmeElberth = new Filme();
        filmeElberth.impressao();

        Filme filmeMatrix = new Filme();
        filmeMatrix.titulo = "Matrix";
        filmeMatrix.ano = 1999;
        filmeMatrix.avaliacao = 9.0;
        filmeMatrix.impressao();

        Filme filmeIntesrestelar = new Filme();
        filmeIntesrestelar.titulo = "Interestelar";
        filmeIntesrestelar.ano = 2014;
        filmeIntesrestelar.avaliacao = 9.5;
        filmeIntesrestelar.impressao();


    }
}
