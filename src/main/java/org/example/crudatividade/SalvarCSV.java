package org.example.crudatividade;

import java.io.File;

public abstract class SalvarCSV {

    public void salvar(String caminho) {
        File arquivo = new File(caminho);
        String[] cabecalho = arquivo.exists() ? null : getCabecalho();
        String [][] dados = getDados();
        CSVEscritaLeitura cwr =  new CSVEscritaLeitura();
        cwr.escreverCSV(caminho, cabecalho, dados);
    }

    protected abstract String[] getCabecalho();
    protected abstract String[][] getDados();
}