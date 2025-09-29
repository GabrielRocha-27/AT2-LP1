package org.example.crudatividade.Ex3;

import org.example.crudatividade.SalvarCSV;

public class Remedio extends SalvarCSV {
    private String tipo;
    private int lote;
    private String descricao;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Remedio(String tipo, int lote, String descricao) {
        this.tipo = tipo;
        this.lote = lote;
        this.descricao = descricao;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Tipo","Lote","Descrição"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(tipo),String.valueOf(lote),String.valueOf(descricao)}
        };
    }
}
