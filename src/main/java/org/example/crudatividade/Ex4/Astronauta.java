package org.example.crudatividade.Ex4;

import org.example.crudatividade.SalvarCSV;

public class Astronauta extends SalvarCSV {
    private String nome;
    private int altura;
    private int peso;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public Astronauta(String nome, int altura, int peso) {
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Nome","Altura","Peso"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(nome),String.valueOf(altura),String.valueOf(peso)}
        };
    }
}
