package org.example.crudatividade.Ex3;

import org.example.crudatividade.SalvarCSV;

public class Fotografo extends SalvarCSV {
    private String nome;
    private int qtdFotos;
    private int idade;

    public Fotografo(String nome, int qtdFotos, int idade) {
        this.nome = nome;
        this.qtdFotos = qtdFotos;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQtdFotos() {
        return qtdFotos;
    }

    public void setQtdFotos(int qtdFotos) {
        this.qtdFotos = qtdFotos;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Nome","Qtd.Fotos","Idade"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(nome),String.valueOf(qtdFotos),String.valueOf(idade)}
        };
    }
}
