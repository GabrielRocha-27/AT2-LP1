package org.example.crudatividade.Ex4;

import org.example.crudatividade.SalvarCSV;

public class Navio extends SalvarCSV {
    private String nomeCapitao;
    private String destino;
    private int velocidade;

    public Navio( String nomeCapitao, String destino, int velocidade) {
        this.nomeCapitao = nomeCapitao;
        this.destino = destino;
        this.velocidade = velocidade;
    }

    public String getNomeCapitao() {
        return nomeCapitao;
    }

    public void setNomeCapitao(String nomeCapitao) {
        this.nomeCapitao = nomeCapitao;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Nome Capitão","Destino","Velocidade"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(nomeCapitao),String.valueOf(destino),String.valueOf(velocidade)}
        };
    }
}
