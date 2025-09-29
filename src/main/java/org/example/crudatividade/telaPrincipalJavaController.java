package org.example.crudatividade;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class telaPrincipalJavaController {

    @FXML
    public void abrirEx2 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("telas/Ex2/telaClassesEx2.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Exercício 2");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirEx3 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("telas/Ex3/telaClassesEx3.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Exercício 3");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirEx4 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("telas/Ex4/telaClassesEx4.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Exercício 4");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void abrirEx5 () {
        try {

            Parent tela = FXMLLoader.load(getClass().getResource("telas/Ex5/telaClassesEx5.fxml"));

            Stage novaJanela = new Stage();
            novaJanela.setTitle("Exercício 5");
            novaJanela.setScene(new Scene(tela));
            novaJanela.show();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
