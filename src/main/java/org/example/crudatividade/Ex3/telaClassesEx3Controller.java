package org.example.crudatividade.Ex3;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class telaClassesEx3Controller {
    @FXML
    public void abrirClasse1 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex3/telaClasse1Ex3.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 1 - Ex3");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse2 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex3/telaClasse2Ex3.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 2 - Ex3");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse3 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex3/telaClasse3Ex3.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 3 - Ex3");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
