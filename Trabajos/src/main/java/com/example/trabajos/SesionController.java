package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.io.IOException;

public class SesionController {
    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField passwordVisibleField;

    @FXML
    private CheckBox mostrarPasswordCheckBox;

    @FXML
    private Label mensajeLabel;

    @FXML
    private Label tipoUsuarioLabel;

    private GestorUsuarios gestorUsuarios;
    private boolean esEmpresa;

    @FXML
    public void initialize() {
        passwordVisibleField.textProperty().bindBidirectional(passwordField.textProperty());
        gestorUsuarios = GestorUsuarios.getInstancia();
    }

    public void setTipoUsuario(boolean esEmpresa) {
        this.esEmpresa = esEmpresa;

        if (tipoUsuarioLabel != null) {
            if (esEmpresa) {
                tipoUsuarioLabel.setText("Inicias sesión como: Empresa");
            } else {
                tipoUsuarioLabel.setText("Inicias sesión como: Trabajador");
            }
        }
    }

    @FXML
    protected void onAccederClick() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();

        mensajeLabel.setVisible(false);

        if (email.isEmpty() || password.isEmpty()) {
            mostrarMensaje("Por favor, completa todos los campos");
            return;
        }

        if (!email.contains("@")) {
            mostrarMensaje("Por favor, ingresa un email válido");
            return;
        }

        if (gestorUsuarios.verificarCredenciales(email, password)) {
            Usuario usuario = gestorUsuarios.getUsuarioPorEmail(email);

            if (esEmpresa && !usuario.isEsEmpresa()) {
                mostrarAlertaError("Tipo de usuario incorrecto",
                        "Este correo está registrado como TRABAJADOR.\n\n" +
                                "No puedes acceder al panel de EMPRESAS con esta cuenta.\n\n" +
                                "Por favor, inicia sesión como Trabajador o usa un correo diferente.");
                return;
            }

            if (!esEmpresa && usuario.isEsEmpresa()) {
                mostrarAlertaError("Tipo de usuario incorrecto",
                        "Este correo está registrado como EMPRESA.\n\n" +
                                "No puedes acceder al panel de TRABAJADORES con esta cuenta.\n\n" +
                                "Por favor, inicia sesión como Empresa o usa un correo diferente.");
                return;
            }

            SesionManager.getInstancia().iniciarSesion(usuario);

            mostrarMensaje("Inicio de sesión exitoso");
            if (esEmpresa) {
                abrirPantallaEmpresas();
            } else {
                abrirPantallaTrabajos();
            }
        } else {
            mostrarMensaje("Email o contraseña incorrectos. Verifica tus datos.");
        }
    }

    @FXML
    protected void onCrearCuentaClick() {
        if (esEmpresa) {
            abrirRegistroEmpresa();
        } else {
            abrirRegistroTrabajador();
        }
    }

    @FXML
    protected void onRegresarClick() {
        regresarAPantallaPrincipal();
    }

    @FXML
    protected void onMostrarPasswordChanged() {
        if (mostrarPasswordCheckBox.isSelected()) {
            passwordVisibleField.setText(passwordField.getText());
            passwordVisibleField.setVisible(true);
            passwordVisibleField.setManaged(true);
            passwordField.setVisible(false);
            passwordField.setManaged(false);
        } else {
            passwordField.setText(passwordVisibleField.getText());
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordVisibleField.setVisible(false);
            passwordVisibleField.setManaged(false);
        }
    }

    private void abrirRegistroEmpresa() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Registro.fxml"));
            Parent root = fxmlLoader.load();

            RegistroController controller = fxmlLoader.getController();
            controller.setTipoUsuario(true);

            Stage stage = (Stage) emailField.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("Registro de Empresa");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void abrirRegistroTrabajador() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("RegistroTrabajador.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) emailField.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("Registro de Trabajador");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void abrirPantallaEmpresas() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Empresas.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) emailField.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("Panel de Empresas");

        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error al cargar el panel de empresas");
        }
    }

    private void abrirPantallaTrabajos() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Trabajos.fxml"));
            Parent root = fxmlLoader.load();

            TrabajosController controller = fxmlLoader.getController();
            controller.refrescarTabla();

            Stage stage = (Stage) emailField.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("Buscar Trabajos");

        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error al cargar la pantalla de trabajos");
        }
    }

    private void regresarAPantallaPrincipal() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) emailField.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setMaximized(true);
            stage.setTitle("Sistema de Trabajos");

        } catch (IOException e) {
            e.printStackTrace();
            mostrarMensaje("Error al cargar la pantalla principal");
        }
    }

    private void mostrarMensaje(String mensaje) {
        mensajeLabel.setText(mensaje);
        mensajeLabel.setVisible(true);
    }

    private void mostrarAlertaError(String titulo, String mensaje) {
        Alert alerta = new Alert(AlertType.ERROR);
        alerta.setTitle("Error de acceso");
        alerta.setHeaderText(titulo);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}