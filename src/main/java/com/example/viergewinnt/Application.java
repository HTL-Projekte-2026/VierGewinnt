package com.example.viergewinnt;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        StackPane rootPane = new StackPane();
        Scene scene = new Scene(rootPane, 320, 240);
        stage.setTitle("Vier Gewinnt");
        stage.setScene(scene);
        stage.show();
    }
}
