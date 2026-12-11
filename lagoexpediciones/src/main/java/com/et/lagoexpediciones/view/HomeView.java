package com.et.lagoexpediciones.view;

import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class HomeView {
    public void home(Stage homeStage) {
        TabPane tabPane = new TabPane();

        Tab tabClientes = new Tab("Clientes", new ClienteView().clienteData());
        tabClientes.setClosable(false);
        
        Tab tabEquipos = new Tab("Equipos", new EquipoView().equiposData());
        tabEquipos.setClosable(false);

        tabPane.getTabs().addAll(tabEquipos, tabClientes);

        Scene scene = new Scene(tabPane, 1440, 720);
        homeStage.setTitle("Lago Expediciones - Arriendo de Equipos Outdoor");
        homeStage.setScene(scene);
        homeStage.show();
    }
}
