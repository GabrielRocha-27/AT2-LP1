package org.example.crudatividade.Ex5;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse3Ex5Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Corinthians c = new Corinthians(txf1.getText(), Integer.parseInt(txf2.getText()), txf3.getText());
        System.out.println("Instanciado com sucesso!");

        c.salvar("Corinthians.csv");
    }

}
