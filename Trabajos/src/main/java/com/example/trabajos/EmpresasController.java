package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import java.io.IOException;

public class EmpresasController {

    @FXML
    private javafx.scene.control.Button botonCualquiera;

    @FXML
    protected void onCrearFormularioClick() {
        abrirVentana("Formulario.fxml", "Formulario");
    }

    @FXML
    protected void onAbrirFormularioClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("FormulariosTable.fxml"));
            Parent root = fxmlLoader.load();

            FormulariosTableController controller = fxmlLoader.getController();
            controller.refrescarTabla();

            getStage().setScene(new Scene(root));
            getStage().setMaximized(true);
            getStage().setTitle("Formularios Guardados");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onVolverClick() {
        SesionManager.getInstancia().cerrarSesion();
        abrirVentana("Sesion.fxml", "Iniciar Sesión");
    }

    private void abrirVentana(String fxml, String titulo) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = fxmlLoader.load();

            getStage().setScene(new Scene(root));
            getStage().setMaximized(true);
            getStage().setTitle(titulo);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Stage getStage() {
        return (Stage) botonCualquiera.getScene().getWindow();
    }
}