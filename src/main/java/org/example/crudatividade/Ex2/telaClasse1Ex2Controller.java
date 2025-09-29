package org.example.crudatividade.Ex2;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class telaClasse1Ex2Controller {
    @FXML
    private TextField txf1, txf2;

    @FXML
    public void instanciar(){
        Cidade c = new Cidade(Double.parseDouble(txf1.getText()), Integer.parseInt(txf2.getText()),true);
        System.out.println("Instanciado com sucesso!");

        c.salvar("Cidades.csv");
    }


}
