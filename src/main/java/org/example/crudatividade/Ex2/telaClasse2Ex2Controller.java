package org.example.crudatividade.Ex2;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse2Ex2Controller {

    @FXML
    private TextField txf1, txf2;

    @FXML
    public void instanciar(){
        Noite n = new Noite(txf1.getText(), txf2.getText(),true);
        System.out.println("Instanciado com sucesso!");

        n.salvar("Noite.csv");
    }
}
