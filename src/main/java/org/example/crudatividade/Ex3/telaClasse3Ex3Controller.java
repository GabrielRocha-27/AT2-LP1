package org.example.crudatividade.Ex3;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse3Ex3Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Famoso f = new Famoso(txf1.getText(), txf2.getText(), Integer.parseInt(txf3.getText()));
        System.out.println("Instanciado com sucesso!");

        f.salvar("Famoso.csv");
    }
}
