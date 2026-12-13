package com.et.lagoexpediciones.view;

import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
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

        Scene scene = new Scene(tabPane, 1440, 720);
        homeStage.setTitle("Lago Expediciones - Arriendo de Equipos Outdoor");
        homeStage.setScene(scene);
        homeStage.show();
    }
}
