package org.example.crudatividade.Ex4;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class telaClassesEx4Controller {
    @FXML
    public void abrirClasse1 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex4/telaClasse1Ex4.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 1 - Ex4");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse2 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex4/telaClasse2Ex4.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 2 - Ex4");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse3 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex4/telaClasse3Ex4.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 3 - Ex4");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
