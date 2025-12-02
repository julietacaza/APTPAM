package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.HashSet;
import java.util.Set;

public class TrabajosController {
    @FXML private TableView<Formulario> trabajosTable;
    @FXML private TableColumn<Formulario, String> empresaColumn;
    @FXML private TableColumn<Formulario, String> vacanteColumn;
    @FXML private TableColumn<Formulario, String> sueldoColumn;
    @FXML private TableColumn<Formulario, String> estadoColumn;
    @FXML private TableColumn<Formulario, Void> accionesColumn;
    @FXML private Label mensajeLabel;

    @FXML private ComboBox<String> tipoTrabajoComboBox;
    @FXML private Button limpiarFiltrosButton;
    @FXML private HBox filtrosContainer;

    private Trabajador trabajadorActual;
    private List<Formulario> todosLosFormularios;

    @FXML
    public void initialize() {
        empresaColumn.setCellValueFactory(new PropertyValueFactory<>("nombreEmpresa"));
        vacanteColumn.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        sueldoColumn.setCellValueFactory(new PropertyValueFactory<>("sueldo"));
        estadoColumn.setCellValueFactory(new PropertyValueFactory<>("estadoPostulacion"));

        estadoColumn.setCellFactory(column -> {
            return new TableCell<Formulario, String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty) {
                        setText(null);
                        setStyle("");
                    } else {
                        Formulario formulario = getTableView().getItems().get(getIndex());
                        String estado = obtenerEstadoPostulacion(formulario);

                        switch (estado) {
                            case "PENDIENTE":
                                setText("⏳ En espera");
                                setStyle("-fx-text-fill: #f39c12; -fx-font-weight: bold;");
                                break;
                            case "ACEPTADO":
                                setText("✅ Aceptado");
                                setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
                                break;
                            case "ACEPTADO_CON_NOTA":
                                setText("✅ Aceptado 📝");
                                setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
                                break;
                            case "RECHAZADO":
                                setText("❌ Rechazado");
                                setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
                                break;
                            default:
                                setText("No postulado");
                                setStyle("-fx-text-fill: #7f8c8d;");
                                break;
                        }
                    }
                }
            };
        });

        accionesColumn.setCellFactory(param -> new TableCell<>() {
            private final Button abrirButton = new Button("Abrir");

            {
                abrirButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3;");
                abrirButton.setOnAction(event -> {
                    Formulario formulario = getTableView().getItems().get(getIndex());
                    abrirDetalleFormulario(formulario);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(abrirButton);
                }
            }
        });

        configurarFiltros();
        cargarTrabajadorActual();
        refrescarTabla();
    }

    private void configurarFiltros() {
        cargarTiposTrabajoPredefinidos();

        tipoTrabajoComboBox.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

        limpiarFiltrosButton.setOnAction(event -> limpiarFiltros());
    }

    private void cargarTiposTrabajoPredefinidos() {
        tipoTrabajoComboBox.getItems().clear();
        tipoTrabajoComboBox.getItems().add("Todos los trabajos");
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
                "Cocina ayudante"
        );
        tipoTrabajoComboBox.setValue("Todos los trabajos");
    }

    private void cargarTiposTrabajoDinamicos() {
        Set<String> tiposTrabajo = new HashSet<>();

        for (Formulario formulario : todosLosFormularios) {
            String puesto = formulario.getPuesto();
            if (puesto != null && !puesto.trim().isEmpty()) {
                tiposTrabajo.add(puesto);
            }
        }

        for (String tipo : tiposTrabajo) {
            if (!tipoTrabajoComboBox.getItems().contains(tipo)) {
                tipoTrabajoComboBox.getItems().add(tipo);
            }
        }
    }

    private void aplicarFiltros() {
        if (todosLosFormularios == null || todosLosFormularios.isEmpty()) {
            return;
        }

        List<Formulario> formulariosFiltrados = todosLosFormularios.stream()
                .filter(this::cumpleFiltroTipoTrabajo)
                .collect(Collectors.toList());

        if (formulariosFiltrados.isEmpty()) {
            mensajeLabel.setText("No se encontraron trabajos que coincidan con los filtros seleccionados.");
            mensajeLabel.setVisible(true);
            trabajosTable.setVisible(false);
        } else {
            mensajeLabel.setVisible(false);
            trabajosTable.setVisible(true);
            trabajosTable.getItems().setAll(formulariosFiltrados);
        }
    }

    private boolean cumpleFiltroTipoTrabajo(Formulario formulario) {
        String tipoSeleccionado = tipoTrabajoComboBox.getValue();
        if (tipoSeleccionado == null || "Todos los trabajos".equals(tipoSeleccionado)) {
            return true;
        }

        String puesto = formulario.getPuesto();
        return tipoSeleccionado.equals(puesto);
    }

    private void limpiarFiltros() {
        tipoTrabajoComboBox.setValue("Todos los trabajos");
        aplicarFiltros();
    }

    private void cargarTrabajadorActual() {
        Usuario usuarioActual = SesionManager.getInstancia().getUsuarioActual();
        if (usuarioActual != null && !usuarioActual.isEsEmpresa()) {
            trabajadorActual = GestorUsuarios.getInstancia().getTrabajadorPorEmail(usuarioActual.getEmail());
        }
    }

    public void refrescarTabla() {
        todosLosFormularios = GestorFormularios.getInstancia().getFormularios();

        if (todosLosFormularios.isEmpty()) {
            mensajeLabel.setText("No hay trabajos disponibles en este momento.");
            mensajeLabel.setVisible(true);
            trabajosTable.setVisible(false);
            filtrosContainer.setVisible(false);
        } else {
            mensajeLabel.setVisible(false);
            trabajosTable.setVisible(true);
            filtrosContainer.setVisible(true);

            cargarTiposTrabajoDinamicos();
            aplicarFiltros();
        }
    }

    private String obtenerEstadoPostulacion(Formulario formulario) {
        if (trabajadorActual == null) {
            return "NO_POSTULADO";
        }

        List<Postulacion> postulaciones = GestorPostulaciones.getInstancia().getPostulaciones();
        for (Postulacion postulacion : postulaciones) {
            if (postulacion.getTrabajador().getEmail().equals(trabajadorActual.getEmail()) && postulacion.getFormulario().equals(formulario)) {

                if ("ACEPTADO".equals(postulacion.getEstado()) && postulacion.tieneNotaEmpresa()) {
                    return "ACEPTADO_CON_NOTA";
                }
                return postulacion.getEstado();
            }
        }

        return "NO_POSTULADO";
    }

    private void abrirDetalleFormulario(Formulario formulario) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("DetalleFormulario.fxml"));
            Parent root = fxmlLoader.load();

            DetalleFormularioController controller = fxmlLoader.getController();
            controller.mostrarFormulario(formulario);
            controller.setSoloLectura(true);
            controller.setEsDesdeEmpresas(false);
            controller.setTrabajadorActual(trabajadorActual);

            Stage stage = (Stage) trabajosTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Detalle del Trabajo - " + formulario.getTitulo());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onVolverClick() {
        SesionManager.getInstancia().cerrarSesion();
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Sesion.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) trabajosTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Iniciar Sesión");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}