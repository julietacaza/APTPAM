package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class FormulariosTableController {
    @FXML private TableView<Formulario> formulariosTable;
    @FXML private TableColumn<Formulario, String> tituloColumn;
    @FXML private TableColumn<Formulario, String> fechaColumn;
    @FXML private Label mensajeVacioLabel;

    @FXML
    public void initialize() {
        tituloColumn.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        fechaColumn.setCellValueFactory(new PropertyValueFactory<>("fechaFormateada"));
        cargarFormularios();
    }

    private void cargarFormularios() {
        Usuario usuarioActual = SesionManager.getInstancia().getUsuarioActual();

        if (usuarioActual == null) {
            mensajeVacioLabel.setText("No hay sesión activa. Por favor, inicia sesión.");
            mensajeVacioLabel.setVisible(true);
            formulariosTable.setVisible(false);
            return;
        }

        List<Formulario> todosFormularios = GestorFormularios.getInstancia().getFormularios();
        List<Formulario> formulariosEmpresa = todosFormularios.stream()
                .filter(formulario -> usuarioActual.getEmail().equals(formulario.getEmailEmpresa()))
                .collect(Collectors.toList());

        if (formulariosEmpresa.isEmpty()) {
            mensajeVacioLabel.setText("No hay formularios guardados. Crea un formulario primero.");
            mensajeVacioLabel.setVisible(true);
            formulariosTable.setVisible(false);
        } else {
            mensajeVacioLabel.setVisible(false);
            formulariosTable.setVisible(true);
            formulariosTable.getItems().setAll(formulariosEmpresa);
            formulariosTable.getSelectionModel().selectedItemProperty().addListener(
                    (observable, oldValue, newValue) -> {
                        if (newValue != null) {
                            abrirDetalleFormulario(newValue);
                            formulariosTable.getSelectionModel().clearSelection();
                        }
                    }
            );
        }
    }

    private void abrirDetalleFormulario(Formulario formulario) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("DetalleFormulario.fxml"));
            Parent root = fxmlLoader.load();
            DetalleFormularioController controller = fxmlLoader.getController();
            controller.mostrarFormulario(formulario);
            controller.setEsDesdeEmpresas(true);

            Stage stage = (Stage) formulariosTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Detalle del Formulario - " + formulario.getTitulo());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onVolverClick() {
        regresarAPanelEmpresas();
    }

    private void regresarAPanelEmpresas() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Empresas.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) formulariosTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Panel de Empresas");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void refrescarTabla() {
        cargarFormularios();
    }
}