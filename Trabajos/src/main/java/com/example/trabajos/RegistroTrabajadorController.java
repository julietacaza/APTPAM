package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;

public class RegistroTrabajadorController {
    @FXML private TextField nombreField;
    @FXML private TextField apellidoPaternoField;
    @FXML private TextField apellidoMaternoField;
    @FXML private DatePicker fechaNacimientoPicker;
    @FXML private TextField emailField;
    @FXML private RadioButton masculinoRadio;
    @FXML private RadioButton femeninoRadio;
    @FXML private ComboBox<String> nacionalidadComboBox;
    @FXML private ComboBox<String> estadoCivilComboBox;
    @FXML private TextField rfcField;
    @FXML private TextField curpField;
    @FXML private TextField calleField;
    @FXML private TextField coloniaField;
    @FXML private TextField codigoPostalField;
    @FXML private TextField telefonoField;
    @FXML private TextField herramientasField;
    @FXML private ComboBox<String> cantidadIdiomasComboBox;
    @FXML private VBox idiomasContainer;
    @FXML private ComboBox<String> nivelEstudioComboBox;
    @FXML private TextField especialidadField;
    @FXML private TextField anosExperienciaField;
    @FXML private ComboBox<String> discapacidadComboBox;
    @FXML private TextField experienciaField;
    @FXML private TextArea habilidadesArea;
    @FXML private PasswordField passwordField;
    @FXML private TextField passwordVisibleField;
    @FXML private CheckBox mostrarPasswordCheckBox;
    @FXML private Label mensajeLabel;
    @FXML private Label confirmacionLabel;
    @FXML private Label fechaSeleccionadaLabel;
    @FXML private ToggleGroup generoGroup;

    private GestorUsuarios gestorUsuarios;
    private List<ComboBox<String>> idiomasComboBoxes = new ArrayList<>();

    @FXML
    public void initialize() {
        passwordVisibleField.textProperty().bindBidirectional(passwordField.textProperty());
        gestorUsuarios = GestorUsuarios.getInstancia();

        configurarDatePicker();

        nacionalidadComboBox.getItems().addAll(
                "Mexicana",
                "Estadounidense",
                "Canadiense",
                "Española",
                "Colombiana",
                "Argentina",
                "Chilena",
                "Peruana",
                "Brasileña",
                "Francesa",
                "Alemana",
                "Italiana",
                "Británica",
                "China",
                "Japonesa",
                "Coreana"
        );
        nacionalidadComboBox.setPromptText("Selecciona nacionalidad");

        estadoCivilComboBox.getItems().addAll(
                "Soltero/a",
                "Casado/a",
                "Divorciado/a",
                "Viudo/a",
                "Unión libre"
        );

        nivelEstudioComboBox.getItems().addAll(
                "Primaria",
                "Secundaria",
                "Bachillerato",
                "Técnico",
                "Licenciatura",
                "Maestría",
                "Doctorado"
        );

        discapacidadComboBox.getItems().addAll(
                "Ninguna",
                "Visual",
                "Auditiva",
                "Motriz",
                "Intelectual",
                "Psicosocial"
        );

        cantidadIdiomasComboBox.getItems().addAll(
                "1", "2", "3", "4", "5"
        );
        cantidadIdiomasComboBox.setPromptText("Cantidad de idiomas");

        cantidadIdiomasComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            generarComboBoxIdiomas(newValue);
        });

        agregarValidadorMayusculasIniciales(nombreField);
        agregarValidadorMayusculasIniciales(apellidoPaternoField);
        agregarValidadorMayusculasIniciales(apellidoMaternoField);
        agregarValidadorMayusculasIniciales(especialidadField);
        agregarValidadorMayusculasIniciales(experienciaField);
        agregarValidadorMayusculasIniciales(herramientasField);

        agregarValidadorTelefono();
        agregarValidadorCodigoPostal();
        agregarValidadorRFC();
        agregarValidadorCURP();
        agregarValidadorAnosExperiencia();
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

    private void configurarDatePicker() {
        fechaNacimientoPicker.setEditable(false);

        fechaNacimientoPicker.setPromptText("Selecciona tu fecha de nacimiento");

        LocalDate fechaMaxima = LocalDate.now().minusYears(18);
        fechaNacimientoPicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date.compareTo(fechaMaxima) > 0);

                if (date != null && !empty && date.compareTo(fechaMaxima) <= 0) {
                    setStyle("-fx-background-color: #e8f5e8;");
                }
            }
        });

        fechaNacimientoPicker.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                int edad = Period.between(newValue, LocalDate.now()).getYears();

                fechaSeleccionadaLabel.setText("Fecha: " + newValue.toString() + " (Edad: " + edad + " años)");
                fechaSeleccionadaLabel.setVisible(true);
                fechaSeleccionadaLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");

                if (edad < 18) {
                    fechaSeleccionadaLabel.setText("❌ Debes ser mayor de 18 años. Edad actual: " + edad + " años");
                    fechaSeleccionadaLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
                    fechaNacimientoPicker.setValue(null);
                }
            } else {
                fechaSeleccionadaLabel.setVisible(false);
            }
        });

        fechaSeleccionadaLabel.setVisible(false);
    }

    private void generarComboBoxIdiomas(String cantidad) {
        idiomasContainer.getChildren().clear();
        idiomasComboBoxes.clear();

        if (cantidad != null && !"0".equals(cantidad)) {
            int numIdiomas = Integer.parseInt(cantidad);

            HBox hbox = new HBox();
            hbox.setSpacing(10);

            for (int i = 0; i < numIdiomas; i++) {
                ComboBox<String> comboBox = new ComboBox<>();
                comboBox.getItems().addAll(
                        "Español",
                        "Inglés",
                        "Francés",
                        "Alemán",
                        "Italiano",
                        "Portugués",
                        "Chino Mandarín",
                        "Japonés",
                        "Coreano",
                        "Ruso",
                        "Árabe"
                );
                comboBox.setPrefHeight(25);
                comboBox.setPrefWidth(150);
                comboBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 3; -fx-background-radius: 3; -fx-font-size: 11;");
                comboBox.setPromptText("Idioma " + (i + 1));

                idiomasComboBoxes.add(comboBox);
                hbox.getChildren().add(comboBox);
            }

            idiomasContainer.getChildren().add(hbox);
        }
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

    private void agregarValidadorCURP() {
        curpField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String filteredValue = newValue.replaceAll("[^a-zA-Z0-9]", "");

                filteredValue = filteredValue.toUpperCase();

                if (!filteredValue.equals(newValue)) {
                    curpField.setText(filteredValue);
                }

                if (filteredValue.length() > 18) {
                    curpField.setText(filteredValue.substring(0, 18));
                }
            }
        });
    }

    private void agregarValidadorAnosExperiencia() {
        anosExperienciaField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                anosExperienciaField.setText(newValue.replaceAll("[^\\d]", ""));
            }

            if (newValue.length() > 3) {
                anosExperienciaField.setText(newValue.substring(0, 3));
            }
        });
    }

    @FXML
    protected void onRegistrarClick() {
        if (!validarCampos()) {
            return;
        }

        if (!mostrarConfirmacionDatos()) {
            return;
        }

        String nombre = convertirAMayusculasIniciales(nombreField.getText());
        String apellidoPaterno = convertirAMayusculasIniciales(apellidoPaternoField.getText());
        String apellidoMaterno = convertirAMayusculasIniciales(apellidoMaternoField.getText());

        String nombreCompleto = nombre + " " + apellidoPaterno + " " + apellidoMaterno;
        String email = emailField.getText();
        String password = passwordField.getText();

        if (gestorUsuarios.existeUsuario(email)) {
            Usuario usuarioExistente = gestorUsuarios.getUsuarioPorEmail(email);
            if (usuarioExistente != null && usuarioExistente.isEsEmpresa()) {
                mostrarAlertaError("Email ya registrado como Empresa",
                        "Este email ya está registrado como EMPRESA.\n\n" +
                                "No puedes crear una cuenta de TRABAJADOR con este correo.\n\n" +
                                "Por favor, inicia sesión como Empresa o usa un correo diferente.");
                return;
            } else if (usuarioExistente != null && !usuarioExistente.isEsEmpresa()) {
                mostrarAlertaError("Email ya registrado", "Este email ya está registrado como Trabajador. Por favor, inicia sesión.");
                return;
            }
        }

        String idiomasString = construirIdiomasString();

        gestorUsuarios.registrarTrabajador(
                nombreCompleto,
                email,
                password,
                fechaNacimientoPicker.getValue(),
                obtenerGenero(),
                nacionalidadComboBox.getValue(),
                estadoCivilComboBox.getValue(),
                rfcField.getText().toUpperCase(),
                curpField.getText().toUpperCase(),
                calleField.getText() + ", " + coloniaField.getText(),
                codigoPostalField.getText(),
                telefonoField.getText(),
                herramientasField.getText(),
                idiomasString,
                nivelEstudioComboBox.getValue(),
                especialidadField.getText(),
                anosExperienciaField.getText(),
                discapacidadComboBox.getValue(),
                experienciaField.getText(),
                habilidadesArea.getText()
        );

        mostrarConfirmacion("¡Registro exitoso! Bienvenido/a " + nombreCompleto);
        limpiarCampos();

        try {
            Thread.sleep(2000); // Esperar 2 segundos para mostrar el mensaje de confirmación
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        onIniciarSesionClick();
    }

    private String construirIdiomasString() {
        StringBuilder idiomas = new StringBuilder();

        for (int i = 0; i < idiomasComboBoxes.size(); i++) {
            String idioma = idiomasComboBoxes.get(i).getValue();
            if (idioma != null && !idioma.isEmpty()) {
                if (idiomas.length() > 0) {
                    idiomas.append(", ");
                }
                idiomas.append(idioma);
            }
        }

        return idiomas.length() > 0 ? idiomas.toString() : "No especificado";
    }

    private void mostrarAlertaError(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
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

    private boolean validarCURP(String curp) {
        if (curp == null || curp.isEmpty()) {
            return false;
        }
        return curp.matches("^[A-Z0-9]{18}$");
    }

    private boolean validarCodigoPostal(String codigoPostal) {
        if (codigoPostal == null || codigoPostal.isEmpty()) {
            return false;
        }
        return codigoPostal.matches("^\\d{5}$");
    }

    private boolean validarEdad() {
        if (fechaNacimientoPicker.getValue() == null) {
            return false;
        }

        LocalDate fechaNacimiento = fechaNacimientoPicker.getValue();
        LocalDate fechaActual = LocalDate.now();
        int edad = Period.between(fechaNacimiento, fechaActual).getYears();

        return edad >= 18;
    }

    @FXML
    protected void onIniciarSesionClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Sesion.fxml"));
            Parent root = fxmlLoader.load();

            SesionController controller = fxmlLoader.getController();
            controller.setTipoUsuario(false);

            Stage stage = (Stage) nombreField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Iniciar Sesión");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onRegresarClick() {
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

        resumen.append("INFORMACIÓN PERSONAL:\n");
        resumen.append("• Nombre: ").append(nombreField.getText()).append("\n");
        resumen.append("• Apellido Paterno: ").append(apellidoPaternoField.getText()).append("\n");
        resumen.append("• Apellido Materno: ").append(apellidoMaternoField.getText()).append("\n");
        resumen.append("• Email: ").append(emailField.getText()).append("\n");
        resumen.append("• Fecha de nacimiento: ").append(fechaNacimientoPicker.getValue() != null ?
                fechaNacimientoPicker.getValue().toString() : "No especificada").append("\n");

        if (fechaNacimientoPicker.getValue() != null) {
            int edad = Period.between(fechaNacimientoPicker.getValue(), LocalDate.now()).getYears();
            resumen.append("• Edad: ").append(edad).append(" años\n");
        }

        resumen.append("• Género: ").append(obtenerGenero() != null ? obtenerGenero() : "No especificado").append("\n");
        resumen.append("• Nacionalidad: ").append(nacionalidadComboBox.getValue() != null ?
                nacionalidadComboBox.getValue() : "No especificada").append("\n");
        resumen.append("• Estado civil: ").append(estadoCivilComboBox.getValue() != null ?
                estadoCivilComboBox.getValue() : "No especificado").append("\n");
        resumen.append("• RFC: ").append(rfcField.getText()).append("\n");
        resumen.append("• CURP: ").append(curpField.getText()).append("\n");

        resumen.append("\nINFORMACIÓN DE CONTACTO:\n");
        resumen.append("• Calle: ").append(calleField.getText()).append("\n");
        resumen.append("• Colonia: ").append(coloniaField.getText()).append("\n");
        resumen.append("• Código Postal: ").append(codigoPostalField.getText()).append("\n");
        resumen.append("• Teléfono: ").append(telefonoField.getText()).append("\n");

        resumen.append("\nINFORMACIÓN PROFESIONAL:\n");
        resumen.append("• Herramientas: ").append(herramientasField.getText()).append("\n");
        resumen.append("• Idiomas: ").append(construirIdiomasString()).append("\n");
        resumen.append("• Nivel de estudio: ").append(nivelEstudioComboBox.getValue() != null ?
                nivelEstudioComboBox.getValue() : "No especificado").append("\n");
        resumen.append("• Especialidad: ").append(especialidadField.getText()).append("\n");
        resumen.append("• Años de experiencia: ").append(anosExperienciaField.getText()).append("\n");
        resumen.append("• Discapacidad: ").append(discapacidadComboBox.getValue() != null ?
                discapacidadComboBox.getValue() : "No especificada").append("\n");
        resumen.append("• Experiencia: ").append(experienciaField.getText()).append("\n");
        resumen.append("• Habilidades: ").append(habilidadesArea.getText()).append("\n");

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

    private boolean validarCampos() {
        if (nombreField.getText().isEmpty() || apellidoPaternoField.getText().isEmpty() ||
                emailField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            mostrarAlertaError("Campos obligatorios vacíos", "Por favor, completa los campos obligatorios:\n\n• Nombre\n• Apellido Paterno\n• Email\n• Contraseña");
            return false;
        }

        if (!emailField.getText().contains("@")) {
            mostrarAlertaError("Email inválido", "Por favor, ingresa un email válido");
            return false;
        }

        if (!validarDominioEmail(emailField.getText())) {
            mostrarAlertaError("Dominio de email no permitido",
                    "Solo se permiten correos con terminación:\n\n• @gmail.com\n• @hotmail.com\n\n" +
                            "Email ingresado: " + emailField.getText() + "\n\nPor favor, usa una de estas extensiones.");
            return false;
        }

        if (passwordField.getText().length() < 6) {
            mostrarAlertaError("Contraseña muy corta", "La contraseña debe tener al menos 6 caracteres");
            return false;
        }

        if (fechaNacimientoPicker.getValue() == null) {
            mostrarAlertaError("Fecha de nacimiento requerida", "Por favor, selecciona tu fecha de nacimiento");
            return false;
        }

        if (!validarEdad()) {
            mostrarAlertaError("Edad insuficiente",
                    "Debes ser mayor de 18 años para registrarte.\n\n" +
                            "Fecha seleccionada: " + fechaNacimientoPicker.getValue().toString() + "\n" +
                            "Edad calculada: " + Period.between(fechaNacimientoPicker.getValue(), LocalDate.now()).getYears() + " años\n\n" +
                            "Por favor, selecciona una fecha de nacimiento válida.");
            return false;
        }

        if (obtenerGenero() == null) {
            mostrarAlertaError("Género no seleccionado", "Por favor, selecciona tu género");
            return false;
        }

        if (nacionalidadComboBox.getValue() == null) {
            mostrarAlertaError("Nacionalidad no seleccionada", "Por favor, selecciona tu nacionalidad");
            return false;
        }

        if (rfcField.getText().isEmpty()) {
            mostrarAlertaError("RFC requerido", "Por favor, ingresa tu RFC");
            return false;
        }

        if (!validarRFC(rfcField.getText())) {
            mostrarAlertaError("RFC inválido",
                    "El RFC debe contener solo caracteres alfanuméricos y tener entre 12 y 13 caracteres.\n\n" +
                            "RFC ingresado: " + rfcField.getText() + "\n\n" +
                            "Por favor, ingresa un RFC válido.");
            return false;
        }

        if (curpField.getText().isEmpty()) {
            mostrarAlertaError("CURP requerido", "Por favor, ingresa tu CURP");
            return false;
        }

        if (!validarCURP(curpField.getText())) {
            mostrarAlertaError("CURP inválido",
                    "La CURP debe contener solo caracteres alfanuméricos y tener exactamente 18 caracteres.\n\n" +
                            "CURP ingresado: " + curpField.getText() + " (" + curpField.getText().length() + " caracteres)\n\n" +
                            "Por favor, ingresa una CURP válida de 18 caracteres.");
            return false;
        }

        if (codigoPostalField.getText().isEmpty()) {
            mostrarAlertaError("Código Postal requerido", "Por favor, ingresa tu código postal");
            return false;
        }

        if (!validarCodigoPostal(codigoPostalField.getText())) {
            mostrarAlertaError("Código Postal inválido",
                    "El código postal debe contener exactamente 5 dígitos numéricos.\n\n" +
                            "Código Postal ingresado: " + codigoPostalField.getText() + " (" + codigoPostalField.getText().length() + " dígitos)\n\n" +
                            "Por favor, ingresa un código postal válido de 5 dígitos.");
            return false;
        }

        if (cantidadIdiomasComboBox.getValue() != null && !"0".equals(cantidadIdiomasComboBox.getValue())) {
            for (ComboBox<String> comboBox : idiomasComboBoxes) {
                if (comboBox.getValue() == null) {
                    mostrarAlertaError("Idiomas incompletos", "Por favor, selecciona todos los idiomas que indicaste");
                    return false;
                }
            }
        }

        if (!telefonoField.getText().isEmpty() && !validarTelefono(telefonoField.getText())) {
            mostrarAlertaError("Teléfono inválido",
                    "El teléfono debe tener exactamente 10 dígitos numéricos.\n\n" +
                            "Teléfono ingresado: " + telefonoField.getText() + " (" + telefonoField.getText().length() + " dígitos)\n\n" +
                            "Por favor, ingresa un número de teléfono válido de 10 dígitos o deja el campo vacío.");
            return false;
        }

        return true;
    }

    private String obtenerGenero() {
        if (masculinoRadio.isSelected()) {
            return "Masculino";
        } else if (femeninoRadio.isSelected()) {
            return "Femenino";
        }
        return null;
    }

    private void mostrarError(String mensaje) {
        mensajeLabel.setText(mensaje);
        mensajeLabel.setVisible(true);
        confirmacionLabel.setVisible(false);
    }

    private void mostrarConfirmacion(String mensaje) {
        confirmacionLabel.setText(mensaje);
        confirmacionLabel.setVisible(true);
        mensajeLabel.setVisible(false);
    }

    private void limpiarCampos() {
        nombreField.clear();
        apellidoPaternoField.clear();
        apellidoMaternoField.clear();
        fechaNacimientoPicker.setValue(null);
        emailField.clear();
        masculinoRadio.setSelected(false);
        femeninoRadio.setSelected(false);
        nacionalidadComboBox.getSelectionModel().clearSelection();
        estadoCivilComboBox.getSelectionModel().clearSelection();
        rfcField.clear();
        curpField.clear();
        calleField.clear();
        coloniaField.clear();
        codigoPostalField.clear();
        telefonoField.clear();
        herramientasField.clear();
        cantidadIdiomasComboBox.getSelectionModel().clearSelection();
        idiomasContainer.getChildren().clear();
        idiomasComboBoxes.clear();
        nivelEstudioComboBox.getSelectionModel().clearSelection();
        especialidadField.clear();
        anosExperienciaField.clear();
        discapacidadComboBox.getSelectionModel().clearSelection();
        experienciaField.clear();
        habilidadesArea.clear();
        passwordField.clear();
        passwordVisibleField.clear();
        mostrarPasswordCheckBox.setSelected(false);
        fechaSeleccionadaLabel.setVisible(false);
        mensajeLabel.setVisible(false);
        confirmacionLabel.setVisible(false);
    }
}