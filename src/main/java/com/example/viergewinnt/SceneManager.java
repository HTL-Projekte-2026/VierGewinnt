package com.example.viergewinnt;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SceneManager {
    private final Stage stage;
    private Scene scene = null;

    public SceneManager(Stage stage) {
        this.stage = stage;
    }

    public void switchTo(String fxmlPath) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource(fxmlPath));
        Parent root = fxmlLoader.load();
        Object controller = fxmlLoader.getController();
        if (controller instanceof IManageScene) {
            ((IManageScene)controller).setSceneManager(this);
        }

        if (scene == null)
            scene = new Scene(root);
        else 
            scene.setRoot(root);

        stage.setScene(scene);
        stage.show();
    }

    public void addCss(String cssPath) throws IOException {
        String css = getClass().getResource(cssPath).toExternalForm(); // add stylesheet
        scene.getStylesheets().add(css);
    }
}
