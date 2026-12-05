package com.example.viergewinnt;

import javafx.application.ConditionalFeature;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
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

        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("gameView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("Vier Gewinnt");
        stage.setScene(scene);
        stage.show();
    }
}
