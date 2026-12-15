package edu.rico.tutorial.tutorialclase.diseguimientorubrica.controllers;

import edu.rico.tutorial.tutorialclase.diseguimientorubrica.navigation.NavigationAware;
import edu.rico.tutorial.tutorialclase.diseguimientorubrica.navigation.NavigationManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Elemento2Controller implements NavigationAware {
    @FXML
    private TextField txtBusqueda;
    @FXML
    private Label lblTexto;
    @FXML
    private void initialize(){
        txtBusqueda.textProperty().addListener(((obs, anterior, nuevo) -> {
            lblTexto.setText("Texto escrito: " + nuevo);
        }));
    }

    @FXML
    public void irAElemento3(ActionEvent actionEvent) {
    }

    @Override
    public void setNavigationManager(NavigationManager manager) {

    }
}
