package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ButtonBar;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Optional;

public class RegistroController {
    @FXML private TextField nombreField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private TextField passwordVisibleField;
    @FXML private CheckBox mostrarPasswordCheckBox;
    @FXML private Label mensajeLabel;
    @FXML private Label confirmacionLabel;
    @FXML private Label tipoUsuarioLabel;
    @FXML private VBox camposEmpresaBox;
    @FXML private ComboBox<String> tipoEmpresaComboBox;
    @FXML private TextField telefonoField;
    @FXML private ComboBox<String> sectorActividadComboBox;
    @FXML private TextArea actividadEconomicaArea;
    @FXML private TextField calleField;
    @FXML private TextField coloniaField;
    @FXML private TextField codigoPostalField;
    @FXML private TextField rfcField;
    @FXML private TextField razonSocialField;

    private GestorUsuarios gestorUsuarios;
    private boolean esEmpresa;

    @FXML
    public void initialize() {
        passwordVisibleField.textProperty().bindBidirectional(passwordField.textProperty());
        gestorUsuarios = GestorUsuarios.getInstancia();
        inicializarComboBoxes();
        camposEmpresaBox.setVisible(false);
        camposEmpresaBox.setManaged(false);
        agregarValidadorMayusculasIniciales(nombreField);
        agregarValidadorMayusculasIniciales(razonSocialField);
        agregarValidadorMayusculasIniciales(actividadEconomicaArea);

        agregarValidadorTelefono();
        agregarValidadorCodigoPostal();
        agregarValidadorRFC();
    }

    private void agregarValidadorMayusculasIniciales(TextField textField) {
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String textoFormateado = convertirAMayusculasIniciales(newValue);
                if (!textoFormateado.equals(newValue)) {
                    textField.setText(textoFormateado);
                    textField.positionCaret(textoFormateado.length());
                }
            }
        });
    }

    private void agregarValidadorMayusculasIniciales(TextArea textArea) {
        textArea.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String textoFormateado = convertirAMayusculasIniciales(newValue);
                if (!textoFormateado.equals(newValue)) {
                    textArea.setText(textoFormateado);
                    textArea.positionCaret(textoFormateado.length());
                }
            }
        });
    }

    private String convertirAMayusculasIniciales(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }

        String[] palabras = texto.split("\\s+");
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < palabras.length; i++) {
            String palabra = palabras[i];
            if (!palabra.isEmpty()) {
                String palabraFormateada = palabra.substring(0, 1).toUpperCase() +
                        palabra.substring(1).toLowerCase();
                resultado.append(palabraFormateada);

                if (i < palabras.length - 1) {
                    resultado.append(" ");
                }
            }
        }

        return resultado.toString();
    }

    private void inicializarComboBoxes() {
        tipoEmpresaComboBox.getItems().addAll(
                "Persona Física",
                "Persona Moral",
                "Sociedad Anónima",
                "Sociedad de Responsabilidad Limitada",
                "Empresa Individual"
        );

        sectorActividadComboBox.getItems().addAll(
                "Agricultura, ganadería y pesca",
                "Industria manufacturera",
                "Comercio",
                "Servicios",
                "Tecnología e informática",
                "Construcción",
                "Salud",
                "Educación",
                "Finanzas y seguros",
                "Transporte y logística",
                "Turismo y hospedaje"
        );
    }

    private void agregarValidadorTelefono() {
        telefonoField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                telefonoField.setText(newValue.replaceAll("[^\\d]", ""));
            }

            if (newValue.length() > 10) {
                telefonoField.setText(newValue.substring(0, 10));
            }
        });
    }

    private void agregarValidadorCodigoPostal() {
        codigoPostalField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                codigoPostalField.setText(newValue.replaceAll("[^\\d]", ""));
            }

            if (newValue.length() > 5) {
                codigoPostalField.setText(newValue.substring(0, 5));
            }
        });
    }

    private void agregarValidadorRFC() {
        rfcField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String filteredValue = newValue.replaceAll("[^a-zA-Z0-9]", "");

                filteredValue = filteredValue.toUpperCase();

                if (!filteredValue.equals(newValue)) {
                    rfcField.setText(filteredValue);
                }

                if (filteredValue.length() > 13) {
                    rfcField.setText(filteredValue.substring(0, 13));
                }
            }
        });
    }

    public void setTipoUsuario(boolean esEmpresa) {
        this.esEmpresa = esEmpresa;

        if (tipoUsuarioLabel != null) {
            if (esEmpresa) {
                tipoUsuarioLabel.setText("Te registras como: Empresa");
                camposEmpresaBox.setVisible(true);
                camposEmpresaBox.setManaged(true);
            } else {
                tipoUsuarioLabel.setText("Te registras como: Trabajador");
                camposEmpresaBox.setVisible(false);
                camposEmpresaBox.setManaged(false);
            }
        }
    }

    @FXML
    protected void onRegistrarClick() {
        String nombre = convertirAMayusculasIniciales(nombreField.getText());
        String email = emailField.getText();
        String password = passwordField.getText();

        if (nombre.isEmpty() || email.isEmpty() || password.isEmpty()) {
            mostrarAlertaError("Campos obligatorios vacíos", "Por favor, completa todos los campos obligatorios");
            return;
        }

        if (!email.contains("@")) {
            mostrarAlertaError("Email inválido", "Por favor, ingresa un email válido");
            return;
        }

        if (!validarDominioEmail(email)) {
            mostrarAlertaError("Dominio de email no permitido",
                    "Solo se permiten correos con terminación:\n\n• @gmail.com\n• @hotmail.com\n\nPor favor, usa una de estas extensiones.");
            return;
        }

        if (password.length() < 6) {
            mostrarAlertaError("Contraseña muy corta", "La contraseña debe tener al menos 6 caracteres");
            return;
        }

        if (gestorUsuarios.existeUsuario(email)) {
            Usuario usuarioExistente = gestorUsuarios.getUsuarioPorEmail(email);
            if (usuarioExistente != null) {
                if (esEmpresa && !usuarioExistente.isEsEmpresa()) {
                    mostrarAlertaError("Email ya registrado como Trabajador",
                            "Este email ya está registrado como TRABAJADOR.\n\n" +
                                    "No puedes crear una cuenta de EMPRESA con este correo.\n\n" +
                                    "Por favor, inicia sesión como Trabajador o usa un correo diferente.");
                    return;
                } else if (!esEmpresa && usuarioExistente.isEsEmpresa()) {
                    mostrarAlertaError("Email ya registrado como Empresa",
                            "Este email ya está registrado como EMPRESA.\n\n" +
                                    "No puedes crear una cuenta de TRABAJADOR con este correo.\n\n" +
                                    "Por favor, inicia sesión como Empresa o usa un correo diferente.");
                    return;
                } else {
                    mostrarAlertaError("Email ya registrado", "Este email ya está registrado. Por favor, inicia sesión.");
                    return;
                }
            }
        }

        if (esEmpresa) {
            if (tipoEmpresaComboBox.getValue() == null || telefonoField.getText().isEmpty() ||
                    sectorActividadComboBox.getValue() == null || actividadEconomicaArea.getText().isEmpty() ||
                    calleField.getText().isEmpty() || coloniaField.getText().isEmpty() || codigoPostalField.getText().isEmpty() ||
                    rfcField.getText().isEmpty() || razonSocialField.getText().isEmpty()) {

                mostrarAlertaError("Campos de empresa incompletos", "Por favor, completa todos los campos de información de la empresa");
                return;
            }

            if (!validarTelefono(telefonoField.getText())) {
                mostrarAlertaError("Teléfono inválido",
                        "El teléfono debe tener exactamente 10 dígitos numéricos.\n\n" +
                                "Teléfono ingresado: " + telefonoField.getText() + " (" + telefonoField.getText().length() + " dígitos)\n\n" +
                                "Por favor, ingresa un número de teléfono válido de 10 dígitos.");
                return;
            }

            if (!validarRFC(rfcField.getText())) {
                mostrarAlertaError("RFC inválido",
                        "El RFC debe contener solo caracteres alfanuméricos y tener entre 12 y 13 caracteres.\n\n" +
                                "RFC ingresado: " + rfcField.getText() + "\n\n" +
                                "Por favor, ingresa un RFC válido.");
                return;
            }

            if (!validarCodigoPostal(codigoPostalField.getText())) {
                mostrarAlertaError("Código Postal inválido",
                        "El código postal debe contener exactamente 5 dígitos numéricos.\n\n" +
                                "Código Postal ingresado: " + codigoPostalField.getText() + " (" + codigoPostalField.getText().length() + " dígitos)\n\n" +
                                "Por favor, ingresa un código postal válido de 5 dígitos.");
                return;
            }
        }

        if (!mostrarConfirmacionDatos()) {
            return;
        }

        realizarRegistro(nombre, email, password);
    }

    private void mostrarAlertaError(String titulo, String mensaje) {
        Alert alerta = new Alert(AlertType.ERROR);
        alerta.setTitle("Error en los datos");
        alerta.setHeaderText(titulo);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private boolean validarDominioEmail(String email) {
        String emailLowerCase = email.toLowerCase();
        return emailLowerCase.endsWith("@gmail.com") || emailLowerCase.endsWith("@hotmail.com");
    }

    private boolean validarTelefono(String telefono) {
        return telefono.matches("\\d{10}");
    }

    private boolean validarRFC(String rfc) {
        if (rfc == null || rfc.isEmpty()) {
            return false;
        }
        return rfc.matches("^[A-Z0-9]{12,13}$");
    }

    private boolean validarCodigoPostal(String codigoPostal) {
        if (codigoPostal == null || codigoPostal.isEmpty()) {
            return false;
        }
        return codigoPostal.matches("^\\d{5}$");
    }

    @FXML
    protected void onIniciarSesionClick() {
        regresarASesion();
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

    private boolean mostrarConfirmacionDatos() {
        StringBuilder resumen = new StringBuilder();
        resumen.append("¿Estás seguro de que los siguientes datos son correctos?\n\n");

        resumen.append("INFORMACIÓN BÁSICA:\n");
        resumen.append("• Nombre: ").append(nombreField.getText()).append("\n");
        resumen.append("• Email: ").append(emailField.getText()).append("\n");
        resumen.append("• Tipo de usuario: ").append(esEmpresa ? "Empresa" : "Buscador").append("\n");

        if (esEmpresa) {
            resumen.append("\nINFORMACIÓN DE LA EMPRESA:\n");
            resumen.append("• Tipo de empresa: ").append(tipoEmpresaComboBox.getValue()).append("\n");
            resumen.append("• Teléfono: ").append(telefonoField.getText()).append("\n");
            resumen.append("• Sector de actividad: ").append(sectorActividadComboBox.getValue()).append("\n");
            resumen.append("• Actividad económica: ").append(actividadEconomicaArea.getText()).append("\n");
            resumen.append("• Calle: ").append(calleField.getText()).append("\n");
            resumen.append("• Colonia: ").append(coloniaField.getText()).append("\n");
            resumen.append("• Código Postal: ").append(codigoPostalField.getText()).append("\n");
            resumen.append("• RFC: ").append(rfcField.getText()).append("\n");
            resumen.append("• Razón Social: ").append(razonSocialField.getText()).append("\n");
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Registro");
        confirmacion.setHeaderText("Revisa tus datos antes de continuar");
        confirmacion.setContentText(resumen.toString());
        ButtonType botonSi = new ButtonType("Sí, guardar datos");
        ButtonType botonNo = new ButtonType("No, corregir datos");
        ButtonType botonCancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);

        confirmacion.getButtonTypes().setAll(botonSi, botonNo, botonCancelar);

        Optional<ButtonType> resultado = confirmacion.showAndWait();

        if (resultado.isPresent()) {
            if (resultado.get() == botonSi) {
                return true;
            } else if (resultado.get() == botonNo) {
                mostrarError("Por favor, revisa y corrige tus datos antes de continuar.");
                return false;
            }
        }

        return false;
    }

    private void realizarRegistro(String nombre, String email, String password) {
        if (esEmpresa) {
            String razonSocial = convertirAMayusculasIniciales(razonSocialField.getText());
            String actividadEconomica = convertirAMayusculasIniciales(actividadEconomicaArea.getText());
            String domicilioCompleto = calleField.getText() + ", " + coloniaField.getText() + ", " + codigoPostalField.getText();

            gestorUsuarios.registrarEmpresa(
                    nombre, email, password,
                    tipoEmpresaComboBox.getValue(),
                    telefonoField.getText(),
                    sectorActividadComboBox.getValue(),
                    actividadEconomica,
                    domicilioCompleto,
                    codigoPostalField.getText(),
                    rfcField.getText().toUpperCase(),
                    razonSocial
            );
        } else {
            gestorUsuarios.registrarUsuario(nombre, email, password, false);
        }

        confirmacionLabel.setText("¡Registro exitoso! Bienvenido/a " + nombre);
        confirmacionLabel.setVisible(true);
        mensajeLabel.setVisible(false);

        limpiarCampos();

        new Thread(() -> {
            try {
                Thread.sleep(2000);
                javafx.application.Platform.runLater(this::regresarASesion);
            } catch (InterruptedException e) {
                e.printStackTrace();
                javafx.application.Platform.runLater(this::regresarASesion);
            }
        }).start();
    }

    private void regresarASesion() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Sesion.fxml"));
            Parent root = fxmlLoader.load();

            SesionController controller = fxmlLoader.getController();
            controller.setTipoUsuario(esEmpresa);

            Stage stage = (Stage) nombreField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Iniciar Sesión");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void regresarAPantallaPrincipal() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) nombreField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Sistema de Trabajos");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void mostrarError(String mensaje) {
        mensajeLabel.setText(mensaje);
        mensajeLabel.setVisible(true);
        confirmacionLabel.setVisible(false);
    }

    private void limpiarCampos() {
        nombreField.clear();
        emailField.clear();
        passwordField.clear();
        passwordVisibleField.clear();
        mostrarPasswordCheckBox.setSelected(false);

        if (esEmpresa) {
            tipoEmpresaComboBox.getSelectionModel().clearSelection();
            telefonoField.clear();
            sectorActividadComboBox.getSelectionModel().clearSelection();
            actividadEconomicaArea.clear();
            calleField.clear();
            coloniaField.clear();
            codigoPostalField.clear();
            rfcField.clear();
            razonSocialField.clear();
        }
    }
}