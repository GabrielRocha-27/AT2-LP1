package org.example.crudatividade.Ex2;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse3Ex2Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Luz l = new Luz(txf1.getText(), txf2.getText(),txf3.getText());
        System.out.println("Instanciado com sucesso!");

        l.salvar("Luz.csv");
    }
}
