package com.example.trabajos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class PostulantesController {

    @FXML
    private TableView<Postulacion> postulantesTable;

    @FXML
    private TableColumn<Postulacion, String> nombreColumn;

    @FXML
    private TableColumn<Postulacion, String> estadoColumn;

    @FXML
    private TableColumn<Postulacion, Void> accionesColumn;

    @FXML
    private Label mensajeVacioLabel;

    private Formulario formularioActual;

    public void setFormulario(Formulario formulario) {
        this.formularioActual = formulario;
        cargarPostulantes();
    }

    @FXML
    public void initialize() {
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombreTrabajador"));
        estadoColumn.setCellValueFactory(new PropertyValueFactory<>("estadoFormateado"));

        nombreColumn.setCellFactory(column -> {
            return new TableCell<Postulacion, String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty) {
                        setText(null);
                        setStyle("");
                    } else {
                        setText(item);
                        setStyle("-fx-text-fill: #3498db; -fx-font-weight: bold; -fx-cursor: hand;");
                        setOnMouseClicked(event -> {
                            if (event.getClickCount() == 1) {
                                Postulacion postulacion = getTableView().getItems().get(getIndex());
                                if (postulacion != null) {
                                    abrirDetalleTrabajador(postulacion.getTrabajador());
                                }
                            }
                        });
                    }
                }
            };
        });

        accionesColumn.setCellFactory(param -> new TableCell<>() {
            private final HBox botonesContainer = new HBox(5);
            private final Button aceptarButton = new Button("Aceptar");
            private final Button rechazarButton = new Button("Rechazar");
            private final Button notaButton = new Button("Nota");

            {
                aceptarButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                rechazarButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                notaButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");

                aceptarButton.setOnAction(event -> {
                    Postulacion postulacion = getTableView().getItems().get(getIndex());
                    manejarAceptarPostulante(postulacion);
                });

                rechazarButton.setOnAction(event -> {
                    Postulacion postulacion = getTableView().getItems().get(getIndex());
                    manejarRechazarPostulante(postulacion);
                });

                notaButton.setOnAction(event -> {
                    Postulacion postulacion = getTableView().getItems().get(getIndex());
                    abrirVentanaNota(postulacion);
                });

                botonesContainer.getChildren().addAll(aceptarButton, rechazarButton, notaButton);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Postulacion postulacion = getTableView().getItems().get(getIndex());
                    String estado = postulacion.getEstado();

                    switch (estado) {
                        case "ACEPTADO":
                            aceptarButton.setDisable(true);
                            aceptarButton.setText("Aceptado");
                            aceptarButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            rechazarButton.setDisable(true);
                            rechazarButton.setText("Rechazar");
                            rechazarButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            notaButton.setDisable(false);
                            if (postulacion.tieneNotaEmpresa()) {
                                notaButton.setText("📝 Nota");
                                notaButton.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            } else {
                                notaButton.setText("Nota");
                                notaButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            }
                            break;
                        case "RECHAZADO":
                            aceptarButton.setDisable(true);
                            aceptarButton.setText("Aceptar");
                            aceptarButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            rechazarButton.setDisable(true);
                            rechazarButton.setText("Rechazado");
                            rechazarButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            notaButton.setDisable(true);
                            notaButton.setText("Nota");
                            notaButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            break;
                        default:
                            aceptarButton.setDisable(false);
                            aceptarButton.setText("Aceptar");
                            aceptarButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            rechazarButton.setDisable(false);
                            rechazarButton.setText("Rechazar");
                            rechazarButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            notaButton.setDisable(true);
                            notaButton.setText("Nota");
                            notaButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 3; -fx-font-size: 11;");
                            break;
                    }

                    setGraphic(botonesContainer);
                }
            }
        });
    }

    private void abrirVentanaNota(Postulacion postulacion) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Notas.fxml"));
            Parent root = fxmlLoader.load();

            NotasController controller = fxmlLoader.getController();
            controller.setPostulacion(postulacion);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Enviar Nota - " + postulacion.getTrabajador().getNombre());
            stage.setResizable(false);
            stage.showAndWait();

            cargarPostulantes();

        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir la ventana de nota: " + e.getMessage());
        }
    }

    private void cargarPostulantes() {
        if (formularioActual != null) {
            List<Postulacion> postulaciones = GestorPostulaciones.getInstancia().getPostulacionesPorFormulario(formularioActual);

            if (postulaciones.isEmpty()) {
                mensajeVacioLabel.setVisible(true);
                postulantesTable.setVisible(false);
            } else {
                mensajeVacioLabel.setVisible(false);
                postulantesTable.setVisible(true);
                postulantesTable.getItems().setAll(postulaciones);
            }
        }
    }

    private void abrirDetalleTrabajador(Trabajador trabajador) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("DetalleTrabajador.fxml"));
            Parent root = fxmlLoader.load();

            DetalleTrabajadorController controller = fxmlLoader.getController();
            controller.mostrarTrabajador(trabajador);
            controller.setFormularioAnterior(formularioActual);

            Stage stage = (Stage) postulantesTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Perfil de " + trabajador.getNombre());

        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir el perfil del trabajador: " + e.getMessage());
        }
    }

    private void manejarAceptarPostulante(Postulacion postulacion) {
        String estadoActual = postulacion.getEstado();

        if ("ACEPTADO".equals(estadoActual) || "RECHAZADO".equals(estadoActual)) {
            mostrarMensajeInformacion("Acción no permitida", "No se puede modificar el estado una vez que se ha tomado una decisión.\n\n" + postulacion.getTrabajador().getNombre() + " ya está " + ("ACEPTADO".equals(estadoActual) ? "ACEPTADO" : "RECHAZADO") + ".");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Aceptación");
        confirmacion.setHeaderText("¿Aceptar a " + postulacion.getTrabajador().getNombre() + "?");
        confirmacion.setContentText("⚠️ **ACCIÓN DEFINITIVA** ⚠️\n\nUna vez aceptado, no podrás cambiar esta decisión.\n\nEsta acción notificará al trabajador que ha sido aceptado para la vacante: " + formularioActual.getPuesto() + "\n\n¿Estás seguro de que deseas continuar?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            postulacion.setEstado("ACEPTADO");
            actualizarTabla();
            mostrarMensajeExito("✅ " + postulacion.getTrabajador().getNombre() + " ha sido ACEPTADO definitivamente para la vacante");
        }
    }

    private void manejarRechazarPostulante(Postulacion postulacion) {
        String estadoActual = postulacion.getEstado();

        if ("ACEPTADO".equals(estadoActual) || "RECHAZADO".equals(estadoActual)) {
            mostrarMensajeInformacion("Acción no permitida", "No se puede modificar el estado una vez que se ha tomado una decisión.\n\n" + postulacion.getTrabajador().getNombre() + " ya está " + ("ACEPTADO".equals(estadoActual) ? "ACEPTADO" : "RECHAZADO") + ".");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Rechazo");
        confirmacion.setHeaderText("¿Rechazar a " + postulacion.getTrabajador().getNombre() + "?");
        confirmacion.setContentText("⚠️ **ACCIÓN DEFINITIVA** ⚠️\n\nUna vez rechazado, no podrás cambiar esta decisión.\n\nEsta acción notificará al trabajador que no ha sido seleccionado para la vacante: " + formularioActual.getPuesto() + "\n\n¿Estás seguro de que deseas continuar?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            postulacion.setEstado("RECHAZADO");
            actualizarTabla();
            mostrarMensajeExito("❌ " + postulacion.getTrabajador().getNombre() + " ha sido RECHAZADO definitivamente para la vacante");
        }
    }

    private void actualizarTabla() {
        postulantesTable.refresh();
    }

    private void mostrarMensajeExito(String mensaje) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Decisión Confirmada");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarMensajeInformacion(String titulo, String mensaje) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(titulo);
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

    @FXML
    private void onVolverClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("DetalleFormulario.fxml"));
            Parent root = fxmlLoader.load();

            DetalleFormularioController controller = fxmlLoader.getController();
            controller.mostrarFormulario(formularioActual);
            controller.setEsDesdeEmpresas(true);

            Stage stage = (Stage) postulantesTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.setTitle("Detalle del Formulario - " + formularioActual.getTitulo());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}