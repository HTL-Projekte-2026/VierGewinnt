package com.example.viergewinnt.frontend;

import java.io.IOException;

import com.example.viergewinnt.IManageScene;
import com.example.viergewinnt.SceneManager;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class StartScreenController implements IManageScene {
    // startScreen
    @FXML Button startButton;

    // playerNameFields
    @FXML Label indicatorLabel;
    @FXML TextField playerNameTextField;
    @FXML Button sendButton;

    SceneManager sm = null;

    @Override
    public void setSceneManager(SceneManager sm) {
        this.sm = sm;
    }

    @FXML
    public void onStartButtonClick() throws IOException {
        if (sm != null) {
            sm.switchTo("playerNameFields.fxml");
            // sm.addCss("style.css");
        }
    }
}
