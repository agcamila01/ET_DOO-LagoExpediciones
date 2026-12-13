package com.et.lagoexpediciones.view;

import com.et.lagoexpediciones.controller.ClienteController;
import com.et.lagoexpediciones.model.Cliente;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class ClienteCRUDView {
    private final ClienteController clienteController;
    private final Cliente clienteEditado;
    private final Stage ventana = new Stage();

    private final TextField txtRun = new TextField();
    private final TextField txtNombre = new TextField();
    private final TextField txtApellido = new TextField();
    private final TextField txtTelefono = new TextField();
    private final TextField txtCorreo = new TextField();

    public ClienteCRUDView(ClienteController clienteController, Cliente clienteEditado) {
        this.clienteController = clienteController;
        this.clienteEditado = clienteEditado;
    }

    public void mostrar(Window ventanaPrincipal) {
        ventana.initOwner(ventanaPrincipal);
        ventana.initModality(Modality.WINDOW_MODAL);
        Scene escena = new Scene(crearFormulario());
        escena.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        ventana.setScene(escena);
        ventana.setResizable(false);

        if (clienteEditado == null) {
            ventana.setTitle("Registrar cliente");
        } else {
            ventana.setTitle("Editar cliente " + clienteEditado.getNombreCompleto());
            llenarFormulario(clienteEditado);
        }

        ventana.showAndWait();
    }

    private VBox crearFormulario() {
        Label lblTitulo = new Label("Datos del cliente");
        lblTitulo.getStyleClass().add("titulo-seccion");

        txtRun.setPromptText("12345678-9");
        txtNombre.setPromptText(Cliente.MIN_LARGO_NOMBRE + " a " + Cliente.MAX_LARGO_NOMBRE + " caracteres");
        txtApellido.setPromptText(Cliente.MIN_LARGO_NOMBRE + " a " + Cliente.MAX_LARGO_NOMBRE + " caracteres");
        txtTelefono.setPromptText("+56912345678");
        txtCorreo.setPromptText("nombre@correo.cl");

        GridPane gridFormulario = new GridPane();
        gridFormulario.setHgap(10);
        gridFormulario.setVgap(10);
        gridFormulario.addRow(0, new Label("RUN:"), txtRun);
        gridFormulario.addRow(1, new Label("Nombre:"), txtNombre);
        gridFormulario.addRow(2, new Label("Apellido:"), txtApellido);
        gridFormulario.addRow(3, new Label("Teléfono:"), txtTelefono);
        gridFormulario.addRow(4, new Label("Correo:"), txtCorreo);

        Button btnGuardar = new Button(clienteEditado == null ? "Registrar" : "Guardar cambios");
        Button btnCancelar = new Button("Cancelar");
        btnGuardar.setDefaultButton(true);
        btnCancelar.setCancelButton(true);

        btnGuardar.getStyleClass().add("btn-primario");

        btnGuardar.setOnAction(e -> guardar());
        btnCancelar.setOnAction(e -> ventana.close());

        HBox filaBotones = new HBox(10, btnGuardar, btnCancelar);
        for (Button btn : new Button[] {btnGuardar, btnCancelar}) {
            btn.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(btn, Priority.ALWAYS);
        }

        VBox formulario = new VBox(10, lblTitulo, gridFormulario, filaBotones);
        formulario.setPadding(new Insets(15));
        formulario.setMinWidth(320);
        formulario.getStyleClass().add("tarjeta");
        return formulario;
    }

    private void guardar() {
        try {
            if (clienteEditado == null) {
                Cliente cliente = new Cliente(txtRun.getText().trim(), txtNombre.getText().trim(), txtApellido.getText().trim(), txtTelefono.getText().trim(), txtCorreo.getText().trim());
                clienteController.registrarCliente(cliente);
                mostrarMensaje(Alert.AlertType.INFORMATION, "Cliente registrado correctamente.");
            } else {
                Cliente cliente = new Cliente(clienteEditado.getId(), txtRun.getText().trim(), txtNombre.getText().trim(), txtApellido.getText().trim(), txtTelefono.getText().trim(), txtCorreo.getText().trim());
                clienteController.actualizarCliente(cliente);
                mostrarMensaje(Alert.AlertType.INFORMATION, "Cliente actualizado correctamente.");
            }
            ventana.close();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void llenarFormulario(Cliente cliente) {
        txtRun.setText(cliente.getRun());
        txtNombre.setText(cliente.getNombre());
        txtApellido.setText(cliente.getApellido());
        txtTelefono.setText(cliente.getTelefono());
        txtCorreo.setText(cliente.getCorreo());
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje) {
        String texto = (mensaje == null || mensaje.isBlank())
                ? "Ocurrió un error inesperado. Intente nuevamente."
                : mensaje;
        Alert alerta = new Alert(tipo, texto);
        alerta.initOwner(ventana);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
