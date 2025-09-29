package org.example.crudatividade.Ex2;

import org.example.crudatividade.SalvarCSV;

public class Noite extends SalvarCSV {
    private String clima;
    private String tipoLua;
    private boolean deito;

    public Noite(String clima, String tipoLua, boolean deito) {
        this.clima = clima;
        this.tipoLua = tipoLua;
        this.deito = deito;
    }

    public String getClima() {
        return clima;
    }

    public void setClima(String clima) {
        this.clima = clima;
    }

    public String getTipoLua() {
        return tipoLua;
    }

    public void setTipoLua(String tipoLua) {
        this.tipoLua = tipoLua;
    }

    public boolean isDeito() {
        return deito;
    }

    public void setDeito(boolean deito) {
        this.deito = deito;
    }

    @Override
    protected String[] getCabecalho() {
        return new String[]{
                "Clima","Tipo da Lua","Me Deito"
        };
    }

    @Override
    protected String[][] getDados() {
        return new String[][]{
                {String.valueOf(clima),String.valueOf(tipoLua),String.valueOf(deito)}
        };
    }
}
