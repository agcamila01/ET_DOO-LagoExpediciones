package com.et.lagoexpediciones.view;

import java.util.List;

import com.et.lagoexpediciones.controller.EquipoController;
import com.et.lagoexpediciones.model.Bicicleta;
import com.et.lagoexpediciones.model.Carpa;
import com.et.lagoexpediciones.model.EquipoOutdoor;
import com.et.lagoexpediciones.model.Kayak;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class EquipoCRUDView {
    private static final String CARPA = "Carpa";
    private static final String KAYAK = "Kayak";
    private static final String BICICLETA = "Bicicleta";

    private final EquipoController equipoController;
    private final EquipoOutdoor equipoEditado;
    private final Stage ventana = new Stage();

    private final ComboBox<String> cmbTipoEquipo = new ComboBox<>(FXCollections.observableArrayList(CARPA, KAYAK, BICICLETA));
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

    public EquipoCRUDView(EquipoController equipoController, EquipoOutdoor equipoEditado) {
        this.equipoController = equipoController;
        this.equipoEditado = equipoEditado;
    }

    public void mostrar(Window ventanaPrincipal) {
        ventana.initOwner(ventanaPrincipal);
        ventana.initModality(Modality.WINDOW_MODAL);
        Scene escena = new Scene(crearFormulario());
        escena.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        ventana.setScene(escena);
        ventana.setResizable(false);

        if (equipoEditado == null) {
            ventana.setTitle("Registrar equipo");
            cmbTipoEquipo.setValue(CARPA);
            cmbEstado.setValue(EquipoOutdoor.ESTADOS.get(0));
            cmbCondicion.setValue(EquipoOutdoor.CONDICIONES.get(0));
            txtDias.setText("0");
        } else {
            ventana.setTitle("Editar equipo " + equipoEditado.getCodigo());
            llenarFormulario(equipoEditado);
        }

        ventana.showAndWait();
    }

    private VBox crearFormulario() {
        Label lblTitulo = new Label("Datos del equipo");
        lblTitulo.getStyleClass().add("titulo-seccion");

        txtDias.setPromptText(EquipoOutdoor.MIN_DIAS + " a " + EquipoOutdoor.MAX_DIAS);
        txtTarifa.setPromptText(EquipoOutdoor.MIN_TARIFA + " a " + EquipoOutdoor.MAX_TARIFA);
        txtMarca.setPromptText(EquipoOutdoor.MIN_LARGO_TEXTO + " a " + EquipoOutdoor.MAX_LARGO_TEXTO + " caracteres");
        txtModelo.setPromptText(EquipoOutdoor.MIN_LARGO_TEXTO + " a " + EquipoOutdoor.MAX_LARGO_TEXTO + " caracteres");
        txtCapacidadPersonas.setPromptText(Carpa.MIN_CAPACIDAD + " a " + Carpa.MAX_CAPACIDAD);
        txtCantidadPlazas.setPromptText(Kayak.MIN_PLAZAS + " a " + Kayak.MAX_PLAZAS);
        txtCapacidadMaxima.setPromptText(Kayak.MIN_CAPACIDAD_KG + " a " + Kayak.MAX_CAPACIDAD_KG);
        txtAro.setPromptText("ej: 26 o 27.5");

        cmbEstado.setDisable(true);
        txtDias.setDisable(true);
        for (ComboBox<String> cmb : List.of(cmbTipoEquipo, cmbEstado, cmbCondicion, cmbTipoBicicleta)) {
            cmb.setMaxWidth(Double.MAX_VALUE);
        }

        txtCodigo.setEditable(false);
        txtCodigo.setFocusTraversable(false);
        txtCodigo.setPromptText("Se asigna al registrar");
        txtCodigo.getStyleClass().add("campo-bloqueado");

        GridPane gridComun =  crearGrid();
        gridComun.addRow(0, new Label("Código:"), txtCodigo);
        gridComun.addRow(1, new Label("Tipo:"), cmbTipoEquipo);
        gridComun.addRow(2, new Label("Marca:"), txtMarca);
        gridComun.addRow(3, new Label("Modelo:"), txtModelo);
        gridComun.addRow(4, new Label("Estado:"), cmbEstado);
        gridComun.addRow(5, new Label("Condición:"), cmbCondicion);
        gridComun.addRow(6, new Label("Días arriendo:"), txtDias);
        gridComun.addRow(7, new Label("Tarifa diaria:"), txtTarifa);

        configurarPanel(panelCarpa);
        panelCarpa.addRow(0, new Label("Capacidad (personas):"), txtCapacidadPersonas);
        panelCarpa.add(chkImpermeable, 1, 1);

        configurarPanel(panelKayak);
        panelKayak.addRow(0, new Label("Cantidad de plazas:"), txtCantidadPlazas);
        panelKayak.addRow(1, new Label("Capacidad máx. (kg):"), txtCapacidadMaxima);

        configurarPanel(panelBicicleta);
        panelBicicleta.addRow(0, new Label("Tipo de bicicleta:"), cmbTipoBicicleta);
        panelBicicleta.addRow(1, new Label("Aro:"), txtAro);

        cmbTipoEquipo.valueProperty().addListener((obs, anterior, nuevo) -> {
            mostrarPanelEspecifico(nuevo);
            ventana.sizeToScene();
        });

        Button btnGuardar = new Button(equipoEditado == null ? "Registrar" : "Guardar cambios");
        Button btnCancelar = new Button("Cancelar");
        btnGuardar.setDefaultButton(true);
        btnCancelar.setCancelButton(true);

        btnGuardar.getStyleClass().add("btn-primario");

        btnGuardar.setOnAction(e -> guardar());
        btnCancelar.setOnAction(e -> ventana.close());

        HBox filaBotones = new HBox(10, btnGuardar, btnCancelar);
        for (Button btn : List.of(btnGuardar, btnCancelar)) {
            btn.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(btn, Priority.ALWAYS);
        }

        VBox formulario = new VBox(12, lblTitulo, gridComun, panelEspecifico, filaBotones);
        formulario.setPadding(new Insets(15));
        formulario.setMinWidth(340);
        formulario.getStyleClass().add("tarjeta");
        return formulario;
    }
    
    private void guardar() {
        try {
            EquipoOutdoor equipo = construirEquipo();
            if (equipoEditado == null) {
                equipoController.registrarEquipo(equipo);
                mostrarMensaje(Alert.AlertType.INFORMATION, "Equipo registrado correctamente.");
            } else {
                equipoController.actualizarEquipo(equipo);
                mostrarMensaje(Alert.AlertType.INFORMATION, "Equipo actualizado correctamente.");
            }
            ventana.close();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(Alert.AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private EquipoOutdoor construirEquipo() {
        String tipoEquipo = cmbTipoEquipo.getValue();
        if (tipoEquipo == null) {
            throw new IllegalArgumentException("Seleccione el tipo de equipo.");
        }

        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String estado = cmbEstado.getValue();
        String condicion = cmbCondicion.getValue();
        int dias = leerEntero(txtDias, "Días arriendo");
        int tarifa = leerEntero(txtTarifa, "Tarifa diaria");

        boolean esNuevo = equipoEditado == null;
        int id = esNuevo ? 0 : equipoEditado.getId();
        String codigo = esNuevo ? null : equipoEditado.getCodigo();

        switch (tipoEquipo) {
            case CARPA:
                int capacidad = leerEntero(txtCapacidadPersonas, "Capacidad (personas)");
                boolean impermeable = chkImpermeable.isSelected();
                return esNuevo
                        ? new Carpa(marca, modelo, estado, condicion, dias, tarifa, capacidad, impermeable)
                        : new Carpa(id, codigo, marca, modelo, estado, condicion, dias, tarifa, capacidad, impermeable);
            case KAYAK:
                int plazas = leerEntero(txtCantidadPlazas, "Cantidad de plazas");
                int capacidadMaxima = leerEntero(txtCapacidadMaxima, "Capacidad máx. (kg)");
                return esNuevo
                        ? new Kayak(marca, modelo, estado, condicion, dias, tarifa, plazas, capacidadMaxima)
                        : new Kayak(id, codigo, marca, modelo, estado, condicion, dias, tarifa, plazas, capacidadMaxima);
            case BICICLETA:
                String tipoBicicleta = cmbTipoBicicleta.getValue();
                double aro = leerDecimal(txtAro, "Aro");
                return esNuevo
                        ? new Bicicleta(marca, modelo, estado, condicion, dias, tarifa, tipoBicicleta, aro)
                        : new Bicicleta(id, codigo, marca, modelo, estado, condicion, dias, tarifa, tipoBicicleta, aro);
            default:
                throw new IllegalArgumentException("Tipo de equipo no válido.");
        }
    }

    private void llenarFormulario(EquipoOutdoor equipo) {
        txtCodigo.setText(equipo.getCodigo());
        cmbTipoEquipo.setValue(equipo.getTipoEquipo());
        cmbTipoEquipo.setDisable(true);
        txtMarca.setText(equipo.getMarca());
        txtModelo.setText(equipo.getModelo());
        cmbEstado.setValue(equipo.getEstado());
        cmbCondicion.setValue(equipo.getCondicion());
        txtDias.setText(String.valueOf(equipo.getDiasArriendo()));
        txtTarifa.setText(String.valueOf(equipo.getTarifaDiaria()));

        if (equipo instanceof Carpa carpa) {
            txtCapacidadPersonas.setText(String.valueOf(carpa.getCapacidadPersonas()));
            chkImpermeable.setSelected(carpa.isEsImpermeable());
        } else if (equipo instanceof Kayak kayak) {
            txtCantidadPlazas.setText(String.valueOf(kayak.getCantidadPlazas()));
            txtCapacidadMaxima.setText(String.valueOf(kayak.getCapacidadMaxima()));
        } else if (equipo instanceof Bicicleta bicicleta) {
            cmbTipoBicicleta.setValue(bicicleta.getTipoBicicleta());
            txtAro.setText(String.valueOf(bicicleta.getAro()));
        }
    }

    private void mostrarPanelEspecifico(String tipoEquipo) {
        if (CARPA.equals(tipoEquipo)) {
            panelEspecifico.getChildren().setAll(panelCarpa);
        } else if (KAYAK.equals(tipoEquipo)) {
            panelEspecifico.getChildren().setAll(panelKayak);
        } else if (BICICLETA.equals(tipoEquipo)) {
            panelEspecifico.getChildren().setAll(panelBicicleta);
        } else {
            panelEspecifico.getChildren().clear();
        }
    }

    private GridPane crearGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        return grid;
    }

    private void configurarPanel(GridPane panel) {
        panel.setHgap(10);
        panel.setVgap(10);
        panel.setPadding(new Insets(10, 0, 0, 0));
        panel.getStyleClass().add("panel-especifico");
    }

    private int leerEntero(TextField campo, String nombreCampo) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' debe ser un número entero.");
        }
    }

    private double leerDecimal(TextField campo, String nombreCampo) {
        try {
            return Double.parseDouble(campo.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' debe ser un número");
        }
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
