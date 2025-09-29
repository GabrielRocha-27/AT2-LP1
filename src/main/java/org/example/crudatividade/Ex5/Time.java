package org.example.crudatividade.Ex5;

import org.example.crudatividade.SalvarCSV;

public class Time extends SalvarCSV {
    private String nome;
    private int numeroJogadores;
    private String formacaoTatica;

    public Time( String nome, int numeroJogadores, String formacaoTatica) {
        this.formacaoTatica = formacaoTatica;
        this.numeroJogadores = numeroJogadores;
        this.nome = nome;
    }

    public String getFormacaoTatica() {
        return formacaoTatica;
    }

    public void setFormacaoTatica(String formacaoTatica) {
        this.formacaoTatica = formacaoTatica;
    }

    public int getNumeroJogadores() {
        return numeroJogadores;
    }

    public void setNumeroJogadores(int numeroJogadores) {
        this.numeroJogadores = numeroJogadores;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "NomeTime","Qtd.Jogadores","EscalaçãoTatica"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(nome),String.valueOf(numeroJogadores),String.valueOf(formacaoTatica)}
        };
    }
}
