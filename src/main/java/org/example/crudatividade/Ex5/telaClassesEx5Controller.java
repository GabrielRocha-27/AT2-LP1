package org.example.crudatividade.Ex5;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class telaClassesEx5Controller {
    @FXML
    public void abrirClasse1 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex5/telaClasse1Ex5.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 1 - Ex5");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse2 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex5/telaClasse2Ex5.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 2 - Ex5");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse3 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex5/telaClasse3Ex5.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 3 - Ex5");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
