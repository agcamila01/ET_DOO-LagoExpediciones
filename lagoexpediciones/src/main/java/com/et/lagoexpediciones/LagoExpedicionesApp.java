package com.et.lagoexpediciones;

import com.et.lagoexpediciones.view.HomeView;

import javafx.application.Application;
import javafx.stage.Stage;

public class LagoExpedicionesApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        HomeView homeView = new HomeView();
        homeView.home(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
