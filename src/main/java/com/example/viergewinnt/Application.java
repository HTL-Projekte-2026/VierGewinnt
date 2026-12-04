package com.example.viergewinnt;

import javafx.application.ConditionalFeature;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        Logger log = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);
        log.setLevel(Level.ALL);

        // Check whether 3D is supported
        if (!Platform.isSupported(ConditionalFeature.SCENE3D)) {
            log.severe("3D is not supported on this device");
            return;
        }

        StackPane rootPane = new StackPane();
        Scene scene = new Scene(rootPane, 320, 240);
        stage.setTitle("Vier Gewinnt");
        stage.setScene(scene);
        stage.show();
    }
}
