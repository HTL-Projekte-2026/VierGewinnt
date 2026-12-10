package com.example.viergewinnt.frontend;

import com.example.viergewinnt.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class StartScreenController {
    // startScreen
    @FXML Button startButton;

    // playerNameFields
    @FXML Label indicatorLabel;
    @FXML TextField playerNameTextField;
    @FXML Button sendButton;

    SceneManager sceneManager;

    public void setSceneManager(SceneManager sm) {
        sceneManager = sm;
    }

    public void onStartButtonClick() {

    }
}
