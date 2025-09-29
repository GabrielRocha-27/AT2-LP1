package org.example.crudatividade.Ex5;

import org.example.crudatividade.SalvarCSV;

public class Corinthians extends SalvarCSV {
    private String nome;
    private int numeroTrofeus;
    private String patrocinio;

    public Corinthians(String nome, int numeroTrofeus, String patrocinio) {
        this.nome = nome;
        this.numeroTrofeus = numeroTrofeus;
        this.patrocinio = patrocinio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumeroTrofeus() {
        return numeroTrofeus;
    }

    public void setNumeroTrofeus(int numeroTrofeus) {
        this.numeroTrofeus = numeroTrofeus;
    }

    public String getPatrocinio() {
        return patrocinio;
    }

    public void setPatrocinio(String patrocinio) {
        this.patrocinio = patrocinio;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Nome","Qtd.Troféus","Patrocinio"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(nome),String.valueOf(numeroTrofeus),String.valueOf(patrocinio)}
        };
    }
}
