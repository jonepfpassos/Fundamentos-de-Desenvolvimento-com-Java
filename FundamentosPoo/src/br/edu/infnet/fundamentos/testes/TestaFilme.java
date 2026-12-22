package br.edu.infnet.fundamentos.testes;

import br.edu.infnet.fundamentos.model.Filme;

public class TestaFilme {
    public static void main(String[] args){

        Filme filmeDesconhecido = new Filme();
        filmeDesconhecido.avaliar(10);
        filmeDesconhecido.exibirResumo();

        //

        Filme filmeMatrix = new Filme();
        filmeMatrix.setTitulo("Matrix");
        filmeMatrix.setAno(1999);;
        filmeMatrix.avaliar(9.0);
        filmeMatrix.setAno(2000);
        filmeMatrix.impressao();

        //

        Filme filmeIntesrestelar = new Filme();
        filmeIntesrestelar.setTitulo("Interestelar");
        filmeIntesrestelar.setAno(2014);
        filmeIntesrestelar.avaliar(9.5);
        filmeIntesrestelar.exibirResumo();

        //

        Filme outroFilme = new Filme();
        outroFilme.setTitulo("Django Livre");
        outroFilme.setAno(2014);
        outroFilme.avaliar(-20);
        outroFilme.impressao();
    }
}
