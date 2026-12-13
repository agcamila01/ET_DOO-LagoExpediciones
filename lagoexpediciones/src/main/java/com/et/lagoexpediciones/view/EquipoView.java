package com.et.lagoexpediciones.view;

import java.util.List;

import com.et.lagoexpediciones.controller.ClienteController;
import com.et.lagoexpediciones.controller.EquipoController;
import com.et.lagoexpediciones.model.Cliente;
import com.et.lagoexpediciones.model.EquipoOutdoor;
import com.et.lagoexpediciones.model.GeneradorDetalleCobro;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;


public class EquipoView {
    private static final String CARPA = "Carpa";
    private static final String KAYAK = "Kayak";
    private static final String BICICLETA = "Bicicleta";

    private EquipoController equipoController = new EquipoController();
    private ClienteController clienteController = new ClienteController();
    private ObservableList<EquipoOutdoor> listaEquipos = FXCollections.observableArrayList();
    private TableView<EquipoOutdoor> tablaEquipos = new TableView<>();

    private static final String TODOS = "Todos";
    private final FilteredList<EquipoOutdoor> equiposFiltrados = new FilteredList<>(listaEquipos, equipo -> true);
    private final ComboBox<String> cmbFiltroTipo = new ComboBox<>(FXCollections.observableArrayList(TODOS, CARPA, KAYAK, BICICLETA));
    private final TextField txtBuscar = new TextField();

    private static final String ESTADO_DISPONIBLE = EquipoOutdoor.ESTADOS.get(0);
    private static final String ESTADO_ARRENDADO = EquipoOutdoor.ESTADOS.get(1);
    private static final String ESTADO_EN_LIMPIEZA = EquipoOutdoor.ESTADOS.get(2);

    private final ComboBox<Cliente> cmbCliente = new ComboBox<>();
    private final TextField txtDiasArriendo = new TextField();
    private final Button btnArrendar = new Button("Arrendar");
    private final Button btnDevolver = new Button("Devolver");
    private final Button btnTerminarLimpieza = new Button("Terminar limpieza");

    private EquipoOutdoor equipoSeleccionado = null;

    public HBox equiposData() {
        VBox panelIzquierdo = new VBox(10, crearBarraFiltro(), crearBotonesCRUD(), crearTabla());
        VBox.setVgrow(tablaEquipos, Priority.ALWAYS);
        HBox.setHgrow(panelIzquierdo, Priority.ALWAYS);

        HBox contenedorEquipos = new HBox(15, panelIzquierdo, crearPanelArriendo());
        contenedorEquipos.setPadding(new Insets(15));
        cargarEquipos();
        cargarClientes();
        return contenedorEquipos;
    }

    private TableView<EquipoOutdoor> crearTabla() {
        TableColumn<EquipoOutdoor, Integer> columnaId = new TableColumn<>("ID");
        columnaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columnaId.setPrefWidth(40);

        TableColumn<EquipoOutdoor, String> columnaCodigo = new TableColumn<>("Código");
        columnaCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));

        TableColumn<EquipoOutdoor, String> columnaTipo = new TableColumn<>("Tipo");
        columnaTipo.setCellValueFactory(new PropertyValueFactory<>("tipoEquipo"));

        TableColumn<EquipoOutdoor, String> columnaMarca = new TableColumn<>("Marca");
        columnaMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));

        TableColumn<EquipoOutdoor, String> columnaModelo = new TableColumn<>("Modelo");
        columnaModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        TableColumn<EquipoOutdoor, String> columnaEstado = new TableColumn<>("Estado");
        columnaEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        TableColumn<EquipoOutdoor, String> columnaCondicion = new TableColumn<>("Condición");
        columnaCondicion.setCellValueFactory(new PropertyValueFactory<>("condicion"));

        TableColumn<EquipoOutdoor, String> columnaCaracteristicas = new TableColumn<>("Características");
        columnaCaracteristicas.setCellValueFactory(new PropertyValueFactory<>("caracteristicas"));
        columnaCaracteristicas.setPrefWidth(150);

        TableColumn<EquipoOutdoor, Integer> columnaDias = new TableColumn<>("Días arriendo");
        columnaDias.setCellValueFactory(new PropertyValueFactory<>("diasArriendo"));

        TableColumn<EquipoOutdoor, String> columnaTarifa = new TableColumn<>("Tarifa Diaria");
        columnaTarifa.setCellValueFactory(fila -> new SimpleStringProperty(EquipoOutdoor.formatearMonto(fila.getValue().getTarifaDiaria())));

        TableColumn<EquipoOutdoor, String> columnaTotal = new TableColumn<>("Total");
        columnaTotal.setCellValueFactory(fila -> new SimpleStringProperty(EquipoOutdoor.formatearMonto(fila.getValue().calcularCostoArriendo())));

        TableColumn<EquipoOutdoor, String> columnaCliente = new TableColumn<>("Cliente");
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        columnaCliente.setPrefWidth(130);

        tablaEquipos.getColumns().add(columnaId);
        tablaEquipos.getColumns().add(columnaCodigo);
        tablaEquipos.getColumns().add(columnaTipo);
        tablaEquipos.getColumns().add(columnaMarca);
        tablaEquipos.getColumns().add(columnaModelo);
        tablaEquipos.getColumns().add(columnaEstado);
        tablaEquipos.getColumns().add(columnaCondicion);
        tablaEquipos.getColumns().add(columnaCaracteristicas);
        tablaEquipos.getColumns().add(columnaDias);
        tablaEquipos.getColumns().add(columnaTarifa);
        tablaEquipos.getColumns().add(columnaTotal);
        tablaEquipos.getColumns().add(columnaCliente);

        for (TableColumn<EquipoOutdoor, ?> columna : List.of(columnaDias, columnaTarifa, columnaTotal, columnaCliente)) {
            columna.getStyleClass().add("-col-arriendo");
        }

        SortedList<EquipoOutdoor> equiposOrdenados = new SortedList<>(equiposFiltrados);
        equiposOrdenados.comparatorProperty().bind(tablaEquipos.comparatorProperty());
        tablaEquipos.setItems(equiposOrdenados);
        tablaEquipos.setPlaceholder(new Label("No hay equipos para mostrar."));
        tablaEquipos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        tablaEquipos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            equipoSeleccionado = seleccionado;
            actualizarSeccionArriendo(seleccionado);
        });

        return tablaEquipos;
    }

    private HBox crearBarraFiltro() {
        cmbFiltroTipo.setValue(TODOS);
        txtBuscar.setPromptText("Buscar por código, marca, modelo, estado o cliente");
        cmbFiltroTipo.valueProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro());
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro());

        HBox barraFiltro = new HBox(10, new Label("Tipo:"), cmbFiltroTipo, new Label("Buscar:"), txtBuscar);
        barraFiltro.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(txtBuscar, Priority.ALWAYS);
        return barraFiltro;
    }

    private void aplicarFiltro() {
        String tipo = cmbFiltroTipo.getValue();
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();

        equiposFiltrados.setPredicate(equipo -> {
            boolean coincideTipo = tipo == null || TODOS.equals(tipo) || tipo.equals(equipo.getTipoEquipo());
            boolean coincideTexto = texto.isEmpty()
                    || contiene(equipo.getCodigo(), texto)
                    || contiene(equipo.getMarca(), texto)
                    || contiene(equipo.getModelo(), texto)
                    || contiene(equipo.getEstado(), texto)
                    || contiene(equipo.getNombreCliente(), texto)
                    || contiene(equipo.getCaracteristicas(), texto);
            return coincideTipo && coincideTexto;
        });
    }

    private boolean contiene(String valor, String texto) {
        return valor != null && valor.toLowerCase().contains(texto);
    }

    private HBox crearBotonesCRUD() {
        Button btnNuevo = new Button("Nuevo equipo");
        Button btnEditar = new Button("Editar");
        Button btnEliminar = new Button("Eliminar");

        btnNuevo.setOnAction(e -> abrirFormulario(null));
        btnEditar.setOnAction(e -> abrirFormulario(equipoSeleccionado));
        btnEliminar.setOnAction(e -> eliminarEquipo());

        btnNuevo.getStyleClass().add("btn-primario");
        btnEditar.getStyleClass().add("btn-secundario");
        btnEliminar.getStyleClass().add("btn-eliminar");

        btnEditar.disableProperty().bind(tablaEquipos.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tablaEquipos.getSelectionModel().selectedItemProperty().isNull());
        
        HBox filaBotones = new HBox(10, btnNuevo, btnEditar, btnEliminar);
        filaBotones.setAlignment(Pos.CENTER_LEFT);
        return filaBotones;
    }

    private void abrirFormulario(EquipoOutdoor equipo) {
        EquipoCRUDView formulario = new EquipoCRUDView(equipoController, equipo);
        formulario.mostrar(tablaEquipos.getScene().getWindow());
        cargarEquipos();
    }

    private VBox crearPanelArriendo() {
        Label lblTitulo = new Label("Arriendo del equipo seleccionado");
        lblTitulo.getStyleClass().add("-titulo-seccion");

        cmbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente cliente) {
                return cliente == null ? "" : cliente.getNombreCompleto() + " (" + cliente.getRun() + ")";
            }

            @Override
            public Cliente fromString(String string) {
                return null;
            }
        });

        cmbCliente.setPromptText("Seleccione cliente");
        cmbCliente.setMaxWidth(Double.MAX_VALUE);
        cmbCliente.setOnShowing(e -> cargarClientes());

        txtDiasArriendo.setPromptText("1 a " + EquipoOutdoor.MAX_DIAS);

        GridPane gridArriendo = new GridPane();
        gridArriendo.setHgap(10);
        gridArriendo.setVgap(10);
        gridArriendo.addRow(0, new Label("Cliente:"), cmbCliente);
        gridArriendo.addRow(1, new Label("Días:"), txtDiasArriendo);
        GridPane.setHgrow(cmbCliente, Priority.ALWAYS);

        btnArrendar.setOnAction(e -> arrendarEquipo());
        btnDevolver.setOnAction(e -> devolverEquipo());
        btnTerminarLimpieza.setOnAction(e -> terminarLimpieza());

        btnArrendar.getStyleClass().add("btn-primario");
        btnDevolver.getStyleClass().add("btn-secundario");
        btnTerminarLimpieza.getStyleClass().add("btn-secundario");

        VBox columnaBotones = new VBox(8, btnArrendar, btnDevolver, btnTerminarLimpieza);
        for (Button btn : List.of(btnArrendar, btnDevolver, btnTerminarLimpieza)) {
            btn.setMaxWidth(Double.MAX_VALUE);
        }

        VBox panelArriendo = new VBox(12, lblTitulo, gridArriendo, columnaBotones);
        panelArriendo.setPadding(new Insets(10));
        panelArriendo.setMinWidth(320);
        panelArriendo.setMaxWidth(320);
        panelArriendo.getStyleClass().add("tarjeta");
    
        actualizarSeccionArriendo(null);
        return panelArriendo;
    }

    private void actualizarSeccionArriendo(EquipoOutdoor equipo) {
        String estado = equipo == null ? null : equipo.getEstado();
        boolean disponible = ESTADO_DISPONIBLE.equals(estado);

        btnArrendar.setDisable(!disponible);
        btnDevolver.setDisable(!ESTADO_ARRENDADO.equals(estado));
        btnTerminarLimpieza.setDisable(!ESTADO_EN_LIMPIEZA.equals(estado));
        cmbCliente.setDisable(!disponible);
        txtDiasArriendo.setDisable(!disponible);

        if (equipo != null && equipo.getCliente() != null) {
            cmbCliente.setValue(equipo.getCliente());
            txtDiasArriendo.setText(String.valueOf(equipo.getDiasArriendo()));
        } else {
            cmbCliente.setValue(null);
            txtDiasArriendo.clear();
        }
    }
    
    private void eliminarEquipo() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar el equipo " + equipoSeleccionado.getCodigo() + " (" + equipoSeleccionado.getMarca()
                + " " + equipoSeleccionado.getModelo() + ")?",
                ButtonType.YES, ButtonType.NO);
        confirmacion.setHeaderText(null);

        if (confirmacion.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        try {
            equipoController.eliminarEquipo(equipoSeleccionado);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Equipo eliminado correctamente.");
            cargarEquipos();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void arrendarEquipo() {
        try {
            int dias = leerEntero(txtDiasArriendo, "Días");
            EquipoOutdoor equipo = equipoSeleccionado;
            equipoController.arrendarEquipo(equipo, cmbCliente.getValue(), dias);
            mostrarDetalleCobro(equipo, equipo.getNombreCliente());
            cargarEquipos();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
            cargarEquipos();
        }
    }

    private void devolverEquipo() {
        try {
            EquipoOutdoor equipo = equipoSeleccionado;
            equipoController.devolverEquipo(equipo);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Equipo " + equipo.getCodigo() 
                    + " devuelto. Ahora está '" + equipo.getEstado() + "'.");
            cargarEquipos();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
            cargarEquipos();
        }
    }

    private void terminarLimpieza() {
        try {
            EquipoOutdoor equipo = equipoSeleccionado;
            equipoController.terminarLimpieza(equipo);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Equipo " + equipo.getCodigo()
                + " limpio. Ahora está '" + equipo.getEstado() + "'.");
            cargarEquipos();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
            cargarEquipos();
        }
    }

    private void mostrarDetalleCobro(GeneradorDetalleCobro boleta, String nombreCliente) {
        TextArea detalle = new TextArea(boleta.generarDetalleCobro());
        detalle.setEditable(false);
        detalle.getStyleClass().add("detalle-cobro");
        detalle.setPrefSize(420, 330);

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Arriendo registrado");
        alerta.setHeaderText("Arriendo registrado para " + nombreCliente);
        alerta.getDialogPane().setContent(detalle);
        alerta.showAndWait();
    }

    private void cargarClientes() {
        try {
            cmbCliente.getItems().setAll(clienteController.obtenerClientes());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    public void cargarEquipos() {
        tablaEquipos.getSelectionModel().clearSelection();
        try {
            listaEquipos.setAll(equipoController.obtenerEquipos());
        } catch (RuntimeException e) {
            listaEquipos.clear();
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private int leerEntero(TextField campo, String nombreCampo) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' debe ser un número entero.");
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
