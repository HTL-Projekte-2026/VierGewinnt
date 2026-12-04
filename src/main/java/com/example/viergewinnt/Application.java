package com.example.viergewinnt;

import javafx.application.ConditionalFeature;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Check whether 3D is supported
        if (!Platform.isSupported(ConditionalFeature.SCENE3D)) {
            System.out.println("Cannot start the game. 3D is NOT supported !!");
            return;
        }

        StackPane rootPane = new StackPane();
        Scene scene = new Scene(rootPane, 320, 240);
        stage.setTitle("Vier Gewinnt");
        stage.setScene(scene);
        stage.show();
    }
}
