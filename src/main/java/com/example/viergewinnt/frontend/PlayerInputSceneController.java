package com.example.viergewinnt.frontend;

import java.io.IOException;

import com.example.viergewinnt.IManageScene;
import com.example.viergewinnt.SceneManager;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PlayerInputSceneController implements IManageScene {
    SceneManager sm = null;
    
    @FXML
    Button sendButton;

    @FXML
    public void onSendButtonClick() {
        // nothing
    }

    @Override
    public void setSceneManager(SceneManager sm) {
        this.sm = sm;
    }
}
