package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onBuscarEmpleoClick() {
        abrirPantallaSesion(false);
    }

    @FXML
    protected void onOfrecerTrabajoClick() {
        abrirPantallaSesion(true);
    }

    private void abrirPantallaSesion(boolean esEmpresa) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Sesion.fxml"));
            Parent root = fxmlLoader.load();


            SesionController controller = fxmlLoader.getController();
            controller.setTipoUsuario(esEmpresa);

            Stage stage = (Stage) welcomeText.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("Iniciar Sesión");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}