package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;

public class DetalleTrabajadorController {

    @FXML private Label nombreLabel;
    @FXML private Label emailLabel;
    @FXML private Label fechaNacimientoLabel;
    @FXML private Label generoLabel;
    @FXML private Label nacionalidadLabel;
    @FXML private Label estadoCivilLabel;
    @FXML private Label rfcLabel;
    @FXML private Label curpLabel;
    @FXML private Label domicilioLabel;
    @FXML private Label codigoPostalLabel;
    @FXML private Label telefonoLabel;
    @FXML private Label herramientasLabel;
    @FXML private Label idiomasLabel;
    @FXML private Label nivelEstudioLabel;
    @FXML private Label especialidadLabel;
    @FXML private Label anosExperienciaLabel;
    @FXML private Label discapacidadLabel;
    @FXML private Label experienciaLabel;
    @FXML private Label habilidadesLabel;
    @FXML private Button volverButton;

    private Formulario formularioAnterior;

    public void setFormularioAnterior(Formulario formulario) {
        this.formularioAnterior = formulario;
    }

    public void mostrarTrabajador(Trabajador trabajador) {
        nombreLabel.setText(trabajador.getNombre());
        emailLabel.setText(trabajador.getEmail());
        fechaNacimientoLabel.setText(trabajador.getFechaNacimiento() != null ? trabajador.getFechaNacimiento().toString() : "No especificado");
        generoLabel.setText(trabajador.getGenero() != null ? trabajador.getGenero() : "No especificado");
        nacionalidadLabel.setText(trabajador.getNacionalidad() != null ? trabajador.getNacionalidad() : "No especificado");
        estadoCivilLabel.setText(trabajador.getEstadoCivil() != null ? trabajador.getEstadoCivil() : "No especificado");
        rfcLabel.setText(trabajador.getRfc() != null ? trabajador.getRfc() : "No especificado");
        curpLabel.setText(trabajador.getCurp() != null ? trabajador.getCurp() : "No especificado");
        domicilioLabel.setText(trabajador.getDomicilio() != null ? trabajador.getDomicilio() : "No especificado");
        codigoPostalLabel.setText(trabajador.getCodigoPostal() != null ? trabajador.getCodigoPostal() : "No especificado");
        telefonoLabel.setText(trabajador.getTelefono() != null ? trabajador.getTelefono() : "No especificado");
        herramientasLabel.setText(trabajador.getHerramientas() != null ? trabajador.getHerramientas() : "No especificado");
        idiomasLabel.setText(trabajador.getIdiomas() != null ? trabajador.getIdiomas() : "No especificado");
        nivelEstudioLabel.setText(trabajador.getNivelEstudio() != null ? trabajador.getNivelEstudio() : "No especificado");
        especialidadLabel.setText(trabajador.getEspecialidad() != null ? trabajador.getEspecialidad() : "No especificado");
        anosExperienciaLabel.setText(trabajador.getAnosExperiencia() != null ? trabajador.getAnosExperiencia() : "No especificado");
        discapacidadLabel.setText(trabajador.getDiscapacidad() != null ? trabajador.getDiscapacidad() : "No especificado");
        experienciaLabel.setText(trabajador.getExperiencia() != null ? trabajador.getExperiencia() : "No especificado");
        habilidadesLabel.setText(trabajador.getHabilidades() != null ? trabajador.getHabilidades() : "No especificado");
    }

    @FXML
    private void onVolverClick() {
        if (formularioAnterior != null) {
            volverAPostulantes();
        } else {
            Stage stage = (Stage) volverButton.getScene().getWindow();
            stage.close();
        }
    }

    private void volverAPostulantes() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Postulantes.fxml"));
            Parent root = fxmlLoader.load();

            PostulantesController controller = fxmlLoader.getController();
            controller.setFormulario(formularioAnterior);

            Stage stage = (Stage) volverButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Postulantes - " + formularioAnterior.getTitulo());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
