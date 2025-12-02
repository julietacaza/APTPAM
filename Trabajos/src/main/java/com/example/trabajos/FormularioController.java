package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FormularioController {
    @FXML private TextField nombreEmpresaField;
    @FXML private TextField herramientaField;
    @FXML private ComboBox<String> cantidadIdiomasComboBox;
    @FXML private VBox idiomasContainer;
    @FXML private TextField calleField;
    @FXML private TextField coloniaField;
    @FXML private TextField codigoPostalField;
    @FXML private TextField gmailField;
    @FXML private TextField telefonoField;
    @FXML private ComboBox<String> tipoTrabajoComboBox;
    @FXML private TextField otroTrabajoField;
    @FXML private HBox otroTrabajoContainer;
    @FXML private ComboBox<String> horarioEntradaComboBox;
    @FXML private ComboBox<String> horarioSalidaComboBox;
    @FXML private TextField sueldoField;
    @FXML private ComboBox<String> nivelEstudioComboBox;
    @FXML private TextField experienciaField;
    @FXML private TextArea descripcionArea;
    @FXML private Label mensajeLabel;

    private Usuario usuarioActual;
    private List<ComboBox<String>> idiomasComboBoxes = new ArrayList<>();

    @FXML
    public void initialize() {
        nivelEstudioComboBox.getItems().addAll(
                "Primaria",
                "Secundaria",
                "Bachillerato",
                "Técnico",
                "Licenciatura",
                "Maestría",
                "Doctorado"
        );

        tipoTrabajoComboBox.getItems().addAll(
                "Asesor/Consultor",
                "Atención al cliente",
                "Vigilancia/Recepcionista",
                "Tutor/Enseñanza",
                "Artesanías",
                "Jardinería",
                "Limpieza",
                "Repartidor",
                "Cuidado de personas",
                "Trabajo administrativo",
                "Telemercadeo",
                "Guardia de seguridad",
                "Conductor",
                "Cocina ayudante",
                "Otro"
        );

        tipoTrabajoComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if ("Otro".equals(newValue)) {
                otroTrabajoContainer.setVisible(true);
                otroTrabajoContainer.setManaged(true);
            } else {
                otroTrabajoContainer.setVisible(false);
                otroTrabajoContainer.setManaged(false);
                otroTrabajoField.clear();
            }
        });

        cantidadIdiomasComboBox.getItems().addAll(
                "1", "2", "3", "4", "5"
        );

        cantidadIdiomasComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            generarComboBoxIdiomas(newValue);
        });

        List<String> horas = new ArrayList<>();
        for (int i = 7; i < 24; i++) {
            for (int j = 0; j < 60; j += 30) {
                String hora = String.format("%02d:%02d", i, j);
                horas.add(hora);
            }
        }

        horarioEntradaComboBox.getItems().addAll(horas);
        horarioSalidaComboBox.getItems().addAll(horas);

        sueldoField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                sueldoField.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });

        codigoPostalField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                codigoPostalField.setText(newValue.replaceAll("[^\\d]", ""));
            }

            if (newValue.length() > 5) {
                codigoPostalField.setText(newValue.substring(0, 5));
            }
        });

        herramientaField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String textoFormateado = convertirAMayusculasIniciales(newValue);
                if (!textoFormateado.equals(newValue)) {
                    herramientaField.setText(textoFormateado);
                    herramientaField.positionCaret(textoFormateado.length());
                }
            }
        });

        experienciaField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String textoFormateado = convertirAMayusculasIniciales(newValue);
                if (!textoFormateado.equals(newValue)) {
                    experienciaField.setText(textoFormateado);
                    experienciaField.positionCaret(textoFormateado.length());
                }
            }
        });

        descripcionArea.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String textoFormateado = convertirAMayusculasIniciales(newValue);
                if (!textoFormateado.equals(newValue)) {
                    descripcionArea.setText(textoFormateado);
                    descripcionArea.positionCaret(textoFormateado.length());
                }
            }
        });

        otroTrabajoField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                String textoFormateado = convertirAMayusculasIniciales(newValue);
                if (!textoFormateado.equals(newValue)) {
                    otroTrabajoField.setText(textoFormateado);
                    otroTrabajoField.positionCaret(textoFormateado.length());
                }
            }
        });

        otroTrabajoContainer.setVisible(false);
        otroTrabajoContainer.setManaged(false);

        cargarDatosEmpresa();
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

    private void generarComboBoxIdiomas(String cantidad) {
        idiomasContainer.getChildren().clear();
        idiomasComboBoxes.clear();

        if (cantidad != null) {
            int numIdiomas = Integer.parseInt(cantidad);

            HBox horizontalBox = new HBox();
            horizontalBox.setSpacing(8);

            Label labelIdiomas = new Label("Idiomas:");
            labelIdiomas.setStyle("-fx-text-fill: #2c3e50; -fx-font-size: 11; -fx-min-width: 60;");
            horizontalBox.getChildren().add(labelIdiomas);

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
                comboBox.setPrefHeight(30);
                comboBox.setPrefWidth(130);
                comboBox.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 3; -fx-background-radius: 3;");
                comboBox.setPromptText("Idioma " + (i + 1));

                idiomasComboBoxes.add(comboBox);
                horizontalBox.getChildren().add(comboBox);
            }

            idiomasContainer.getChildren().add(horizontalBox);
        }
    }

    private void cargarDatosEmpresa() {
        usuarioActual = SesionManager.getInstancia().getUsuarioActual();

        if (usuarioActual != null) {
            nombreEmpresaField.setText(usuarioActual.getNombre());

            String domicilioCompleto = usuarioActual.getDomicilio();
            if (domicilioCompleto != null && !domicilioCompleto.isEmpty()) {
                String[] partesDomicilio = domicilioCompleto.split(",");
                if (partesDomicilio.length >= 1) {
                    calleField.setText(partesDomicilio[0].trim());
                }
                if (partesDomicilio.length >= 2) {
                    coloniaField.setText(partesDomicilio[1].trim());
                }
                if (partesDomicilio.length >= 3) {
                    codigoPostalField.setText(partesDomicilio[2].trim());
                }
            }

            gmailField.setText(usuarioActual.getEmail());
            telefonoField.setText(usuarioActual.getTelefono());

            nombreEmpresaField.setEditable(false);
            calleField.setEditable(false);
            coloniaField.setEditable(false);
            codigoPostalField.setEditable(false);
            gmailField.setEditable(false);
            telefonoField.setEditable(false);

            nombreEmpresaField.setStyle("-fx-background-color: #f0f0f0;");
            calleField.setStyle("-fx-background-color: #f0f0f0;");
            coloniaField.setStyle("-fx-background-color: #f0f0f0;");
            codigoPostalField.setStyle("-fx-background-color: #f0f0f0;");
            gmailField.setStyle("-fx-background-color: #f0f0f0;");
            telefonoField.setStyle("-fx-background-color: #f0f0f0;");
        }
    }

    @FXML
    protected void onGuardarClick() {
        if (nombreEmpresaField.getText().isEmpty() ||
                herramientaField.getText().isEmpty() ||
                calleField.getText().isEmpty() ||
                coloniaField.getText().isEmpty() ||
                codigoPostalField.getText().isEmpty() ||
                gmailField.getText().isEmpty() ||
                horarioEntradaComboBox.getValue() == null ||
                horarioSalidaComboBox.getValue() == null ||
                sueldoField.getText().isEmpty()) {

            mostrarMensaje("Por favor, completa todos los campos obligatorios");
            return;
        }

        if (tipoTrabajoComboBox.getValue() == null) {
            mostrarMensaje("Por favor, selecciona el tipo de trabajo");
            return;
        }

        if ("Otro".equals(tipoTrabajoComboBox.getValue()) &&
                (otroTrabajoField.getText() == null || otroTrabajoField.getText().trim().isEmpty())) {
            mostrarMensaje("Por favor, especifica el tipo de trabajo en el campo 'Otro'");
            return;
        }

        if (cantidadIdiomasComboBox.getValue() == null) {
            mostrarMensaje("Por favor, selecciona la cantidad de idiomas requeridos");
            return;
        }

        for (int i = 0; i < idiomasComboBoxes.size(); i++) {
            if (idiomasComboBoxes.get(i).getValue() == null) {
                mostrarMensaje("Por favor, selecciona todos los idiomas requeridos");
                return;
            }
        }

        if (!validarCodigoPostal(codigoPostalField.getText())) {
            mostrarMensaje("El código postal debe contener exactamente 5 dígitos numéricos");
            return;
        }

        String puestoFinal;
        if ("Otro".equals(tipoTrabajoComboBox.getValue())) {
            puestoFinal = otroTrabajoField.getText().trim();
        } else {
            puestoFinal = tipoTrabajoComboBox.getValue();
        }

        String domicilioCompleto = calleField.getText() + ", " + coloniaField.getText() + ", " + codigoPostalField.getText();

        String horarioCompleto = horarioEntradaComboBox.getValue() + " - " + horarioSalidaComboBox.getValue();

        String idiomasRequeridos = construirIdiomasRequeridos();

        Formulario nuevoFormulario = new Formulario(
                nombreEmpresaField.getText(),
                herramientaField.getText(),
                idiomasRequeridos,
                domicilioCompleto,
                gmailField.getText(),
                telefonoField.getText(),
                puestoFinal,
                horarioCompleto,
                sueldoField.getText(),
                nivelEstudioComboBox.getValue(),
                experienciaField.getText(),
                descripcionArea.getText(),
                usuarioActual.getEmail()
        );

        GestorFormularios.getInstancia().guardarFormulario(nuevoFormulario);

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Formulario Guardado");
        alert.setHeaderText("¡Formulario guardado exitosamente!");
        alert.setContentText("El formulario ha sido guardado y puede ser visto en 'Abrir formulario'");
        alert.showAndWait();

        mostrarMensaje("Formulario guardado exitosamente");
        limpiarCampos();
        regresarAPanelEmpresas();
    }

    private String construirIdiomasRequeridos() {
        StringBuilder idiomas = new StringBuilder();

        for (int i = 0; i < idiomasComboBoxes.size(); i++) {
            if (i > 0) {
                idiomas.append(", ");
            }
            idiomas.append(idiomasComboBoxes.get(i).getValue());
        }

        return idiomas.toString();
    }

    private boolean validarCodigoPostal(String codigoPostal) {
        if (codigoPostal == null || codigoPostal.isEmpty()) {
            return false;
        }
        return codigoPostal.matches("^\\d{5}$");
    }

    @FXML
    protected void onCancelarClick() {
        regresarAPanelEmpresas();
    }

    private void regresarAPanelEmpresas() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Empresas.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) nombreEmpresaField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Panel de Empresas");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void mostrarMensaje(String mensaje) {
        mensajeLabel.setText(mensaje);
        mensajeLabel.setVisible(true);
    }

    private void limpiarCampos() {
        herramientaField.clear();
        cantidadIdiomasComboBox.getSelectionModel().clearSelection();
        idiomasContainer.getChildren().clear();
        idiomasComboBoxes.clear();
        tipoTrabajoComboBox.getSelectionModel().clearSelection();
        otroTrabajoField.clear();
        otroTrabajoContainer.setVisible(false);
        otroTrabajoContainer.setManaged(false);
        horarioEntradaComboBox.getSelectionModel().clearSelection();
        horarioSalidaComboBox.getSelectionModel().clearSelection();
        sueldoField.clear();
        nivelEstudioComboBox.getSelectionModel().clearSelection();
        experienciaField.clear();
        descripcionArea.clear();
    }
}