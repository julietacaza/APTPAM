package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class NotasController {

    @FXML
    private Label infoTrabajadorLabel;

    @FXML
    private TextArea notaTextArea;

    @FXML
    private Label notaExistenteLabel;

    @FXML
    private Label mensajeLabel;

    @FXML
    private Button enviarButton;

    private Postulacion postulacionActual;

    public void setPostulacion(Postulacion postulacion) {
        this.postulacionActual = postulacion;
        actualizarVista();
    }

    private void actualizarVista() {
        if (postulacionActual != null) {
            String info = String.format("Trabajador: %s\nVacante: %s - %s", postulacionActual.getTrabajador().getNombre(), postulacionActual.getFormulario().getPuesto(), postulacionActual.getFormulario().getNombreEmpresa());
            infoTrabajadorLabel.setText(info);

            if (postulacionActual.tieneNotaEmpresa()) {
                notaTextArea.setText(postulacionActual.getNotaEmpresa());
                notaExistenteLabel.setText("📝 Ya existe una nota para este trabajador. Puedes modificarla.");
                notaExistenteLabel.setVisible(true);
                enviarButton.setText("Actualizar Nota");
            }
        }
    }

    @FXML
    protected void onEnviarClick() {
        if (postulacionActual == null) {
            mostrarError("Error: No hay información de postulación");
            return;
        }

        String nota = notaTextArea.getText().trim();

        if (nota.isEmpty()) {
            mostrarError("Por favor, escribe un mensaje para el trabajador");
            return;
        }

        GestorPostulaciones.getInstancia().actualizarNotaEmpresa(postulacionActual, nota);

        mostrarMensajeExito("✅ Nota enviada exitosamente al trabajador");

        new Thread(() -> {
            try {
                Thread.sleep(2000);
                javafx.application.Platform.runLater(this::cerrarVentana);
            } catch (InterruptedException e) {
                javafx.application.Platform.runLater(this::cerrarVentana);
            }
        }).start();
    }

    @FXML
    protected void onCancelarClick() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) notaTextArea.getScene().getWindow();
        stage.close();
    }

    private void mostrarMensajeExito(String mensaje) {
        mensajeLabel.setText(mensaje);
        mensajeLabel.setVisible(true);
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
