package org.example.crudatividade.Ex5;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse1Ex5Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Time t = new Time(txf1.getText(), Integer.parseInt(txf2.getText()), txf3.getText());
        System.out.println("Instanciado com sucesso!");

        t.salvar("Time.csv");
    }

}
