package org.example.crudatividade.Ex2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class telaClassesEx2Controller {


    @FXML
    public void abrirClasse1 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex2/telaClasse1Ex2.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 1 - Ex2");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse2 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex2/telaClasse2Ex2.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 2 - Ex2");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirClasse3 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("/org/example/crudatividade/telas/Ex2/telaClasse3Ex2.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Classe 3 - Ex2");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
