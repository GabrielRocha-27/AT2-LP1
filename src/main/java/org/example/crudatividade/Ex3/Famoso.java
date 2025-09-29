package org.example.crudatividade.Ex3;

import org.example.crudatividade.SalvarCSV;

public class Famoso extends SalvarCSV {
    private String nome;
    private String profissao;
    private int qtdSeguidor;

    public Famoso(String nome, String profissao, int qtdSeguidor) {
        this.nome = nome;
        this.profissao = profissao;
        this.qtdSeguidor = qtdSeguidor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public int getQtdSeguidor() {
        return qtdSeguidor;
    }

    public void setQtdSeguidor(int qtdSeguidor) {
        this.qtdSeguidor = qtdSeguidor;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Nome","Profissão","Qtd.Seguidores"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(nome),String.valueOf(profissao),String.valueOf(qtdSeguidor)}
        };
    }
}
