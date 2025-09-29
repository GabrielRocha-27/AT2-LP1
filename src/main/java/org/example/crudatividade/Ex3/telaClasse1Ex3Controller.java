package org.example.crudatividade.Ex3;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse1Ex3Controller {

    @FXML
    private TextField txf1, txf2, txf3;

    @FXML
    public void instanciar(){
        Fotografo f = new Fotografo(txf1.getText(), Integer.parseInt(txf2.getText()),Integer.parseInt(txf3.getText()));
        System.out.println("Instanciado com sucesso!");

        f.salvar("Fotografo.csv");
    }

}
