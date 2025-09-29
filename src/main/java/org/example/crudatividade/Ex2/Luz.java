package org.example.crudatividade.Ex2;

import org.example.crudatividade.SalvarCSV;

public class Luz extends SalvarCSV {
    private String local;
    private String reflexo;
    private String cor;

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getReflexo() {
        return reflexo;
    }

    public void setReflexo(String reflexo) {
        this.reflexo = reflexo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Luz(String local, String reflexo, String cor) {
        this.local = local;
        this.reflexo = reflexo;
        this.cor = cor;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Local","Reflexo","Cor"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(local),String.valueOf(reflexo),String.valueOf(cor)}
        };
    }
}
