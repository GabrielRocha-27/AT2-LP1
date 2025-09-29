package org.example.crudatividade.Ex2;

import org.example.crudatividade.SalvarCSV;

public class Cidade extends SalvarCSV {
    private double extensao;
    private int populacao;
    private boolean caos;

    public double getExtensao() {
        return extensao;
    }

    public void setExtensao(double extensao) {
        this.extensao = extensao;
    }

    public int getPopulacao() {
        return populacao;
    }

    public void setPopulacao(int populacao) {
        this.populacao = populacao;
    }

    public boolean isCaos() {
        return caos;
    }

    public void setCaos(boolean caos) {
        this.caos = caos;
    }

    public Cidade(double extensao, int populacao, boolean caos) {
        this.extensao = extensao;
        this.populacao = populacao;
        this.caos = caos;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Extensão","População","Caos"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(extensao),String.valueOf(populacao),String.valueOf(caos)}
        };
    }
}