package com.et.lagoexpediciones.view;

import java.security.PrivateKey;

import com.et.lagoexpediciones.controller.ClienteController;
import com.et.lagoexpediciones.model.Cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ClienteView {
    private ClienteController clienteController = new ClienteController();
    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private TableView<Cliente> tablaClientes = new TableView<>();

    private TextField txtRun = new TextField();
    private TextField txtNombre = new TextField();
    private TextField txtApellido = new TextField();
    private TextField txtTelefono = new TextField();
    private TextField txtCorreo = new TextField();

    private int idSeleccionado = -1;

    public HBox clienteData() {
        HBox contenedorClientes = new HBox(15, crearTabla(), crearFormulario());
        contenedorClientes.setPadding(new Insets(15));
        HBox.setHgrow(tablaClientes, Priority.ALWAYS);
        cargarClientes();
        return contenedorClientes;
    }

    private TableView<Cliente> crearTabla() {
        TableColumn<Cliente, Integer> columnaId = new TableColumn<>("ID");
        columnaId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Cliente, String> columnaRun = new TableColumn<>("RUN");
        columnaRun.setCellValueFactory(new PropertyValueFactory<>("run"));

        TableColumn<Cliente, String> columnaNombre = new TableColumn<>("Nombre");
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Cliente, String> columnaApellido = new TableColumn<>("Apellido");
        columnaApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Cliente, String> columnaTelefono = new TableColumn<>("Teléfono");
        columnaTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        TableColumn<Cliente, String> columnaCorreo = new TableColumn<>("Correo");
        columnaCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        columnaCorreo.setPrefWidth(160);

        tablaClientes.getColumns().add(columnaId);
        tablaClientes.getColumns().add(columnaRun);
        tablaClientes.getColumns().add(columnaNombre);
        tablaClientes.getColumns().add(columnaApellido);
        tablaClientes.getColumns().add(columnaTelefono);
        tablaClientes.getColumns().add(columnaCorreo);

        tablaClientes.setItems(listaClientes);
        tablaClientes.setPlaceholder(new Label("No hay clientes registrados."));
        tablaClientes.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                llenarFormulario(seleccionado);
            }
        });

        return tablaClientes;
    }

    private VBox crearFormulario() {
        Label lblTitulo = new Label("Datos del cliente");
        lblTitulo.setStyle("-fx-font-size: 15px; -fx-font-weight: bold");

        txtRun.setPromptText("12345678-9");
        txtCorreo.setPromptText("nombre@correo.cl");

        GridPane gridFormulario = new GridPane();
        gridFormulario.setHgap(10);
        gridFormulario.setVgap(10);
        gridFormulario.addRow(0, new Label("RUN:"), txtRun);
        gridFormulario.addRow(1, new Label("Nombre"), txtNombre);
        gridFormulario.addRow(2, new Label("Apellido"), txtApellido);
        gridFormulario.addRow(3, new Label("Teléfono:"), txtTelefono);
        gridFormulario.addRow(4, new Label("Correo:"), txtCorreo);

        Button btnRegistrar = new Button("Registrar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        btnRegistrar.setOnAction(e -> registrarCliente());
        btnActualizar.setOnAction(e -> actualizarCliente());
        btnEliminar.setOnAction(e -> eliminarCliente());
        btnLimpiar.setOnAction(e -> limpiarFormulario());

        btnActualizar.disableProperty().bind(tablaClientes.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tablaClientes.getSelectionModel().selectedItemProperty().isNull());
        
        for (Button btn : new Button[] {btnRegistrar, btnActualizar, btnEliminar, btnLimpiar}) {
            btn.setMaxWidth(Double.MAX_VALUE);
        }

        HBox filaBotones1 = new HBox(10, btnRegistrar, btnActualizar);
        HBox filaBotones2 = new HBox(10, btnEliminar, btnLimpiar);
        HBox.setHgrow(btnRegistrar, Priority.ALWAYS);
        HBox.setHgrow(btnActualizar, Priority.ALWAYS);
        HBox.setHgrow(btnEliminar, Priority.ALWAYS);
        HBox.setHgrow(btnLimpiar, Priority.ALWAYS);
        
        VBox formulario = new VBox(12, lblTitulo, gridFormulario, filaBotones1,  filaBotones2);
        formulario.setPadding(new Insets(10));
        formulario.setMinWidth(280);
        formulario.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-background-radius: 5;");
        return formulario;
    }

    private void registrarCliente() {
        try{
            Cliente cliente = new Cliente(txtRun.getText().trim(), txtNombre.getText().trim(), txtApellido.getText().trim(), 
                txtTelefono.getText().trim(), txtCorreo.getText().trim());
            clienteController.registrarCliente(cliente);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Cliente registrado correctamente.");
            cargarClientes();
            limpiarFormulario();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void actualizarCliente() {
        try {
            Cliente cliente = new Cliente(idSeleccionado, txtRun.getText().trim(), txtNombre.getText().trim(), 
                txtApellido.getText().trim(), txtTelefono.getText().trim(), txtCorreo.getText().trim());
            clienteController.actualizarCliente(cliente);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Cliente actualizado correctamente.");
            cargarClientes();
            limpiarFormulario();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void eliminarCliente() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION, 
            "¿Eliminar al cliente " + txtNombre.getText() + " " + txtApellido.getText() + "?",
            ButtonType.YES, ButtonType.NO);
        confirmacion.setHeaderText(null);
        
        if (confirmacion.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        try {
            clienteController.eliminarCliente(idSeleccionado);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Cliente eliminado correctamente.");
            cargarClientes();
            limpiarFormulario();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void cargarClientes() {
        try {
            listaClientes.setAll(clienteController.obtenerClientes());
        } catch (RuntimeException e) {
            listaClientes.clear();
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void llenarFormulario(Cliente cliente) {
        idSeleccionado = cliente.getId();
        txtRun.setText(cliente.getRun());
        txtNombre.setText(cliente.getNombre());
        txtApellido.setText(cliente.getApellido());
        txtTelefono.setText(cliente.getTelefono());
        txtCorreo.setText(cliente.getCorreo());
    }

    private void limpiarFormulario() {
        idSeleccionado = -1;
        txtRun.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        tablaClientes.getSelectionModel().clearSelection();
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
