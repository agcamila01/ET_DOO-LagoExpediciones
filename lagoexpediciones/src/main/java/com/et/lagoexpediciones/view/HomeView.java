package com.et.lagoexpediciones.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomeView {
    public void home(Stage homeStage) {
        TabPane tabPane = new TabPane();

        ClienteView clienteView = new ClienteView();
        Tab tabClientes = new Tab("Clientes", clienteView.clienteData());
        tabClientes.setClosable(false);
        tabClientes.setOnSelectionChanged(e -> {
            if (tabClientes.isSelected()) {
                clienteView.cargarClientes();
            }
        });
        
        EquipoView equipoView = new EquipoView();
        Tab tabEquipos = new Tab("Equipos", equipoView.equiposData());
        tabEquipos.setClosable(false);
        tabEquipos.setOnSelectionChanged(e -> {
            if (tabEquipos.isSelected()) {
                equipoView.cargarEquipos();
            }
        });

        tabPane.getTabs().addAll(tabEquipos, tabClientes);

        Label lblTitulo = new Label("Lago Expediciones");
        lblTitulo.getStyleClass().add("home-titulo");
        Label lblSubtitulo = new Label("Arriendo de Equipos Outdoor");
        lblSubtitulo.getStyleClass().add("home-subtitulo");
        VBox titulos = new VBox(2, lblTitulo, lblSubtitulo);
        titulos.setAlignment(Pos.CENTER_LEFT);

        Region logo = new Region();
        logo.getStyleClass().add("home-logo");

        HBox encabezado = new HBox(14, logo, titulos);
        encabezado.setAlignment(Pos.CENTER_LEFT);
        encabezado.getStyleClass().add("home-encabezado");

        BorderPane contenido = new BorderPane();
        contenido.setTop(encabezado);
        contenido.setCenter(tabPane);

        Scene scene = new Scene(contenido, 1440, 720);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        homeStage.setTitle("Lago Expediciones - Arriendo de Equipos Outdoor");
        homeStage.setScene(scene);
        homeStage.show();
    }
}
