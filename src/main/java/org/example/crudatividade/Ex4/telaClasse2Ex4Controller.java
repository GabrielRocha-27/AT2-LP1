package org.example.crudatividade.Ex4;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse2Ex4Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Navio n = new Navio(txf1.getText(), txf2.getText(), Integer.parseInt(txf3.getText()));
        System.out.println("Instanciado com sucesso!");

        n.salvar("Navio.csv");
    }

}
