package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class DetalleFormularioController {

    @FXML
    private Label tituloLabel;

    @FXML
    private Label nombreEmpresaLabel;

    @FXML
    private Label herramientaLabel;

    @FXML
    private Label idiomasLabel;

    @FXML
    private Label domicilioLabel;

    @FXML
    private Label gmailLabel;

    @FXML
    private Label telefonoLabel;

    @FXML
    private Label puestoLabel;

    @FXML
    private Label horarioLabel;

    @FXML
    private Label sueldoLabel;

    @FXML
    private Label nivelEstudioLabel;

    @FXML
    private Label experienciaLabel;

    @FXML
    private Label descripcionLabel;

    @FXML
    private Label fechaLabel;

    @FXML
    private Button cerrarButton;

    @FXML
    private Button verPostulantesButton;

    @FXML
    private Button aceptarVacanteButton;

    private boolean soloLectura = false;
    private boolean esDesdeEmpresas = false;
    private Formulario formularioActual;
    private Trabajador trabajadorActual;

    public void setSoloLectura(boolean soloLectura) {
        this.soloLectura = soloLectura;
        if (soloLectura) {
            cerrarButton.setText("Volver");
            aceptarVacanteButton.setVisible(true);
            verPostulantesButton.setVisible(false);
        } else {
            aceptarVacanteButton.setVisible(false);
        }
    }

    public void setEsDesdeEmpresas(boolean esDesdeEmpresas) {
        this.esDesdeEmpresas = esDesdeEmpresas;
        verPostulantesButton.setVisible(esDesdeEmpresas);
        if (esDesdeEmpresas) {
            aceptarVacanteButton.setVisible(false);
        }
    }

    public void setTrabajadorActual(Trabajador trabajador) {
        this.trabajadorActual = trabajador;
        actualizarEstadoPostulacion();
    }

    public void mostrarFormulario(Formulario formulario) {
        this.formularioActual = formulario;
        tituloLabel.setText(formulario.getTitulo());
        nombreEmpresaLabel.setText(formulario.getNombreEmpresa());
        herramientaLabel.setText(formulario.getHerramienta());
        idiomasLabel.setText(formulario.getIdiomas());
        domicilioLabel.setText(formulario.getDomicilio());
        gmailLabel.setText(formulario.getGmail());
        telefonoLabel.setText(formulario.getTelefono());
        puestoLabel.setText(formulario.getPuesto());
        horarioLabel.setText(formulario.getHorario());
        sueldoLabel.setText(formulario.getSueldo());
        nivelEstudioLabel.setText(formulario.getNivelEstudio());
        experienciaLabel.setText(formulario.getExperiencia());
        descripcionLabel.setText(formulario.getDescripcion());
        fechaLabel.setText("Publicado: " + formulario.getFechaFormateada());

        if (soloLectura && trabajadorActual != null) {
            actualizarEstadoPostulacion();
        }
    }

    private void actualizarEstadoPostulacion() {
        if (trabajadorActual != null && formularioActual != null) {
            String estado = obtenerEstadoPostulacion();
            Postulacion postulacion = obtenerPostulacionActual();

            switch (estado) {
                case "PENDIENTE":
                    aceptarVacanteButton.setText("⏳ En Espera");
                    aceptarVacanteButton.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                    aceptarVacanteButton.setDisable(true);
                    break;
                case "ACEPTADO":
                    aceptarVacanteButton.setText("✅ Aceptado");
                    aceptarVacanteButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                    aceptarVacanteButton.setDisable(true);

                    if (postulacion != null && postulacion.tieneNotaEmpresa()) {
                        mostrarNotaEmpresa(postulacion.getNotaEmpresa());
                    }
                    break;
                case "RECHAZADO":
                    aceptarVacanteButton.setText("❌ Rechazado");
                    aceptarVacanteButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                    aceptarVacanteButton.setDisable(true);
                    break;
                default:
                    aceptarVacanteButton.setText("Aceptar Vacante");
                    aceptarVacanteButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                    aceptarVacanteButton.setDisable(false);
                    break;
            }
        }
    }

    private Postulacion obtenerPostulacionActual() {
        if (trabajadorActual == null || formularioActual == null) {
            return null;
        }

        List<Postulacion> postulaciones = GestorPostulaciones.getInstancia().getPostulaciones();
        for (Postulacion postulacion : postulaciones) {
            if (postulacion.getTrabajador().getEmail().equals(trabajadorActual.getEmail()) && postulacion.getFormulario().equals(formularioActual)) {
                return postulacion;
            }
        }

        return null;
    }

    private String obtenerEstadoPostulacion() {
        if (trabajadorActual == null || formularioActual == null) {
            return "NO_POSTULADO";
        }

        List<Postulacion> postulaciones = GestorPostulaciones.getInstancia().getPostulaciones();
        for (Postulacion postulacion : postulaciones) {
            if (postulacion.getTrabajador().getEmail().equals(trabajadorActual.getEmail()) && postulacion.getFormulario().equals(formularioActual)) {
                return postulacion.getEstado();
            }
        }

        return "NO_POSTULADO";
    }

    private void mostrarNotaEmpresa(String nota) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("📝 Mensaje de la Empresa");
        alert.setHeaderText("Tienes un mensaje de " + formularioActual.getNombreEmpresa());
        alert.setContentText(nota);
        alert.showAndWait();
    }

    @FXML
    private void onCerrarClick() {
        if (esDesdeEmpresas) {
            regresarATablaFormularios();
        } else if (soloLectura) {
            regresarATablaTrabajos();
        } else {
            Stage stage = (Stage) cerrarButton.getScene().getWindow();
            stage.close();
        }
    }

    @FXML
    private void onVerPostulantesClick() {
        abrirVentanaPostulantes();
    }

    @FXML
    private void onAceptarVacanteClick() {
        if (trabajadorActual == null) {
            mostrarMensaje("Error: No se pudo identificar al trabajador");
            return;
        }

        if (formularioActual == null) {
            mostrarMensaje("Error: No hay información de la vacante");
            return;
        }

        String estadoActual = obtenerEstadoPostulacion();
        if (!"NO_POSTULADO".equals(estadoActual)) {
            switch (estadoActual) {
                case "PENDIENTE":
                    mostrarAlerta("Ya postulado", "Ya te has postulado a esta vacante. Está en espera de revisión.");
                    break;
                case "ACEPTADO":
                    mostrarAlerta("¡Felicidades!", "✅ ¡Felicidades! Has sido aceptado para esta vacante.");
                    break;
                case "RECHAZADO":
                    mostrarAlerta("Estado de postulación", "❌ Lo sentimos, no fuiste seleccionado para esta vacante.");
                    break;
            }
            return;
        }

        Postulacion postulacion = new Postulacion(trabajadorActual, formularioActual, java.time.LocalDateTime.now());

        GestorPostulaciones.getInstancia().agregarPostulacion(postulacion);

        actualizarEstadoPostulacion();

        mostrarAlerta("Postulación exitosa", "✅ ¡Postulación exitosa! Te has postulado a: " + formularioActual.getPuesto() + "\n\nEmpresa: " + formularioActual.getNombreEmpresa() + "\n\nAhora debes esperar a que la empresa revise tu solicitud.");
    }

    private void abrirVentanaPostulantes() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Postulantes.fxml"));
            Parent root = fxmlLoader.load();

            PostulantesController controller = fxmlLoader.getController();
            controller.setFormulario(formularioActual);

            Stage stage = (Stage) cerrarButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Postulantes - " + formularioActual.getTitulo());

        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir la ventana de postulantes: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarMensaje(String mensaje) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void regresarATablaFormularios() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("FormulariosTable.fxml"));
            Parent root = fxmlLoader.load();

            FormulariosTableController controller = fxmlLoader.getController();
            controller.refrescarTabla();

            Stage stage = (Stage) cerrarButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Formularios Guardados");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void regresarATablaTrabajos() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Trabajos.fxml"));
            Parent root = fxmlLoader.load();

            TrabajosController controller = fxmlLoader.getController();
            controller.refrescarTabla();

            Stage stage = (Stage) cerrarButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Trabajos Disponibles");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}