package org.example.crudatividade.Ex5;

import org.example.crudatividade.SalvarCSV;

public class Estadio extends SalvarCSV {
    private int valorIngresso;
    private int numeroTorcida;
    private String nome;

    public Estadio(int valorIngresso, int numeroTorcida, String nome) {
        this.valorIngresso = valorIngresso;
        this.numeroTorcida = numeroTorcida;
        this.nome = nome;
    }

    public int getValorIngresso() {
        return valorIngresso;
    }

    public void setValorIngresso(int valorIngresso) {
        this.valorIngresso = valorIngresso;
    }

    public int getNumeroTorcida() {
        return numeroTorcida;
    }

    public void setNumeroTorcida(int numeroTorcida) {
        this.numeroTorcida = numeroTorcida;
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
                "ValorIngresso","Qtd.Publico","NomeEstadio"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(valorIngresso),String.valueOf(numeroTorcida),String.valueOf(nome)}
        };
    }
}
