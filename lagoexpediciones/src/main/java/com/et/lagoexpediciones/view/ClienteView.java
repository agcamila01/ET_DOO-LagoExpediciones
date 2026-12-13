package com.et.lagoexpediciones.view;

import com.et.lagoexpediciones.controller.ClienteController;
import com.et.lagoexpediciones.model.Cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ClienteView {
    private ClienteController clienteController = new ClienteController();
    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private TableView<Cliente> tablaClientes = new TableView<>();
    private Cliente clienteSeleccionado = null;

    public VBox clienteData() {
        VBox contenedorClientes = new VBox(12, crearBotonesCRUD(), crearTabla());
        VBox.setVgrow(tablaClientes, Priority.ALWAYS);
        contenedorClientes.setPadding(new Insets(15));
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

        TableColumn<Cliente, String> columnaEquipos = new TableColumn<>("Equipos arrendados");
        columnaEquipos.setCellValueFactory(new PropertyValueFactory<>("codigosEquipos"));

        tablaClientes.getColumns().add(columnaId);
        tablaClientes.getColumns().add(columnaRun);
        tablaClientes.getColumns().add(columnaNombre);
        tablaClientes.getColumns().add(columnaApellido);
        tablaClientes.getColumns().add(columnaTelefono);
        tablaClientes.getColumns().add(columnaCorreo);
        tablaClientes.getColumns().add(columnaEquipos);

        tablaClientes.setItems(listaClientes);
        tablaClientes.setPlaceholder(new Label("No hay clientes registrados."));
        tablaClientes.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            clienteSeleccionado = seleccionado;
        });

        return tablaClientes;
    }

    private HBox crearBotonesCRUD() {
        Button btnNuevo = new Button("Nuevo cliente");
        Button btnEditar = new Button("Editar");
        Button btnEliminar = new Button("Eliminar");

        btnNuevo.setOnAction(e -> abrirFormulario(null));
        btnEditar.setOnAction(e -> abrirFormulario(clienteSeleccionado));
        btnEliminar.setOnAction(e -> eliminarCliente());

        btnNuevo.getStyleClass().add("btn-primario");
        btnEditar.getStyleClass().add("btn-secundario");
        btnEliminar.getStyleClass().add("btn-eliminar");

        btnEditar.disableProperty().bind(tablaClientes.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tablaClientes.getSelectionModel().selectedItemProperty().isNull());

        HBox filaBotones = new HBox(10, btnNuevo, btnEditar, btnEliminar);
        filaBotones.setAlignment(Pos.CENTER_LEFT);
        return filaBotones;
    }

    private void abrirFormulario(Cliente cliente) {
        ClienteCRUDView formulario = new ClienteCRUDView(clienteController, cliente);
        formulario.mostrar(tablaClientes.getScene().getWindow());
        cargarClientes();
    }

    private void eliminarCliente() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION, 
                "¿Eliminar al cliente " + clienteSeleccionado.getNombreCompleto() + "?",
                ButtonType.YES, ButtonType.NO);
        confirmacion.setHeaderText(null);
        
        if (confirmacion.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        try {
            clienteController.eliminarCliente(clienteSeleccionado.getId());
            mostrarMensaje(Alert.AlertType.INFORMATION, "Cliente eliminado correctamente.");
            cargarClientes();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    public void cargarClientes() {
        tablaClientes.getSelectionModel().clearSelection();
        try {
            listaClientes.setAll(clienteController.obtenerClientes());
        } catch (RuntimeException e) {
            listaClientes.clear();
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje) {
        String texto = (mensaje == null || mensaje.isBlank())
                ? "Ocurrió un error inesperado. Intente nuevamente."
                : mensaje;
        Alert alerta = new Alert(tipo, texto);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
