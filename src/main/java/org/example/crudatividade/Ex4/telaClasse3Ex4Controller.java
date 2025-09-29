package org.example.crudatividade.Ex4;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse3Ex4Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Astronauta a = new Astronauta(txf1.getText(), Integer.parseInt(txf2.getText()), Integer.parseInt(txf3.getText()));
        System.out.println("Instanciado com sucesso!");

        a.salvar("Astronauta.csv");
    }
}