package org.example.crudatividade.Ex5;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse2Ex5Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Estadio e = new Estadio(Integer.parseInt(txf1.getText()), Integer.parseInt(txf2.getText()), txf3.getText());
        System.out.println("Instanciado com sucesso!");

        e.salvar("Estadio.csv");
    }

}
