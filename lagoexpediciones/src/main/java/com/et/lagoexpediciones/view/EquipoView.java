package com.et.lagoexpediciones.view;

import com.et.lagoexpediciones.controller.ClienteController;
import com.et.lagoexpediciones.controller.EquipoController;
import com.et.lagoexpediciones.model.Bicicleta;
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
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;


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

    private ComboBox<String> cmbTipoEquipo = new ComboBox<>(FXCollections.observableArrayList(CARPA, KAYAK, BICICLETA));
    private final TextField txtCodigo = new TextField();
    private final TextField txtMarca = new TextField();
    private final TextField txtModelo = new TextField();
    private final ComboBox<String> cmbEstado = new ComboBox<>(FXCollections.observableArrayList(EquipoOutdoor.ESTADOS));
    private final ComboBox<String> cmbCondicion = new ComboBox<>(FXCollections.observableArrayList(EquipoOutdoor.CONDICIONES));
    private final TextField txtDias = new TextField();
    private final TextField txtTarifa = new TextField();

    private final TextField txtCapacidadPersonas = new TextField();
    private final CheckBox chkImpermeable = new CheckBox("Es impermeable");

    private final TextField txtCantidadPlazas = new TextField();
    private final TextField txtCapacidadMaxima = new TextField();

    private final ComboBox<String> cmbTipoBicicleta = new ComboBox<>(FXCollections.observableArrayList(Bicicleta.TIPOS));
    private final TextField txtAro = new TextField();

    private final VBox panelEspecifico = new VBox();
    private final GridPane panelCarpa = new GridPane();
    private final GridPane panelKayak = new GridPane();
    private final GridPane panelBicicleta = new GridPane();

    private static final String ESTADO_DISPONIBLE = EquipoOutdoor.ESTADOS.get(0);
    private static final String ESTADO_ARRENDADO = EquipoOutdoor.ESTADOS.get(1);
    private static final String ESTADO_EN_LIMPIEZA = EquipoOutdoor.ESTADOS.get(2);
    
    private final ComboBox<Cliente> cmbCliente = new ComboBox<>();
    private final TextField txtDiasArriendo = new TextField();
    private final Button btnArrendar = new Button("Arrendar");
    private final Button btnDevolver = new Button("Devolver");
    private final Button btnTerminarLimpieza = new Button("Terminar limpieza");

    private int idSeleccionado = -1;
    private String codigoSeleccionado = null;
    private EquipoOutdoor equipoSeleccionado = null;

    public HBox equiposData() {
        VBox panelIzquierdo = new VBox(10, crearBarraFiltro(), crearTabla(), crearPanelArriendo());
        VBox.setVgrow(tablaEquipos, Priority.ALWAYS);
        HBox contenedorEquipos = new HBox(15, panelIzquierdo, crearFormulario());
        contenedorEquipos.setPadding(new Insets(15));
        HBox.setHgrow(panelIzquierdo, Priority.ALWAYS);
        limpiarFormulario();
        cargarEquipos();
        cargarClientes();
        return contenedorEquipos;
    }

    private TableView<EquipoOutdoor> crearTabla() {
        TableColumn<EquipoOutdoor, Integer> columnaId = new TableColumn<>("ID");
        columnaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        columnaId.setPrefWidth(40);

        TableColumn<EquipoOutdoor, String> columnaCodigo = new TableColumn<>("Código");
        columnaCodigo.setCellValueFactory(new PropertyValueFactory<>("código"));

        TableColumn<EquipoOutdoor, String> columnaTipo = new TableColumn<>("Tipo");
        columnaTipo.setCellValueFactory(new PropertyValueFactory<>("tipoEquipo"));

        TableColumn<EquipoOutdoor, String> columnaMarca = new TableColumn<>("Marca");
        columnaMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));

        TableColumn<EquipoOutdoor, String> columnaModelo = new TableColumn<>("Modelo");
        columnaModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        TableColumn<EquipoOutdoor, String> columnaEstado = new TableColumn<>("Estado");
        columnaEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        TableColumn<EquipoOutdoor, String> columnaCondicion = new TableColumn<>("Condición");
        columnaCondicion.setCellValueFactory(new PropertyValueFactory<>("condición"));

        TableColumn<EquipoOutdoor, String> columnaCaracteristicas = new TableColumn<>("Características");
        columnaCaracteristicas.setCellValueFactory(new PropertyValueFactory<>("características"));
        columnaCaracteristicas.setPrefWidth(150);

        TableColumn<EquipoOutdoor, Integer> columnaDias = new TableColumn<>("Días arriendo");
        columnaDias.setCellValueFactory(new PropertyValueFactory<>("dias arriendo"));

        TableColumn<EquipoOutdoor, String> columnaTarifa = new TableColumn<>("Tarifa Diaria");
        columnaTarifa.setCellValueFactory(fila -> new SimpleStringProperty(GeneradorDetalleCobro.formatearMonto(fila.getValue().getTarifaDiaria())));

        TableColumn<EquipoOutdoor, String> columnaTotal = new TableColumn<>("Total");
        columnaTotal.setCellValueFactory(fila -> new SimpleStringProperty(GeneradorDetalleCobro.formatearMonto(fila.getValue().getCostoArriendo())));

        TableColumn<EquipoOutdoor, String> columnaCliente = new TableColumn<>("Cliente");
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("nombre cliente"));
        columnaCliente.setPrefWidth(130);

        tablaEquipos.getColumns().add(columnaMarca);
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

        SortedList<EquipoOutdoor> equiposOrdenados = new SortedList<>(equiposFiltrados);
        equiposOrdenados.comparatorProperty().bind(tablaEquipos.comparatorProperty());
        tablaEquipos.setItems(equiposOrdenados);
        tablaEquipos.setPlaceholder(new Label("No hay equipos para mostrar."));
        tablaEquipos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        tablaEquipos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                llenarFormulario(seleccionado);
            }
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
    
}
