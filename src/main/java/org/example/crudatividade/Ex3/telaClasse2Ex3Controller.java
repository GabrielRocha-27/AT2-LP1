package org.example.crudatividade.Ex3;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse2Ex3Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Remedio r = new Remedio(txf1.getText(), Integer.parseInt(txf2.getText()), txf3.getText());
        System.out.println("Instanciado com sucesso!");

        r.salvar("Remedio.csv");
    }

}
