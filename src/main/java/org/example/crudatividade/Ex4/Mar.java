package org.example.crudatividade.Ex4;

import org.example.crudatividade.SalvarCSV;

public class Mar extends SalvarCSV {
    private int profundidade;
    private int qtdAnimais;
    private int numeroOndas;

    public int getProfundidade() {
        return profundidade;
    }

    public void setProfundidade(int profundidade) {
        this.profundidade = profundidade;
    }

    public int getQtdAnimais() {
        return qtdAnimais;
    }

    public void setQtdAnimais(int qtdAnimais) {
        this.qtdAnimais = qtdAnimais;
    }

    public int getNumeroOndas() {
        return numeroOndas;
    }

    public void setNumeroOndas(int numeroOndas) {
        this.numeroOndas = numeroOndas;
    }

    public Mar(int profundidade, int qtdAnimais, int numeroOndas) {
        this.profundidade = profundidade;
        this.qtdAnimais = qtdAnimais;
        this.numeroOndas = numeroOndas;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Profundidade","Qtd.Animais","Qtd.Ondas"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(profundidade),String.valueOf(qtdAnimais),String.valueOf(numeroOndas)}
        };
    }
}
