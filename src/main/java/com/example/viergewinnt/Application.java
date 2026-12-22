package com.example.viergewinnt;

import com.example.viergewinnt.backend.Player;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.example.viergewinnt.backend.*;


import java.io.IOException;

public class Application extends javafx.application.Application {
    static public Player p1 = new Player();
    static public Player p2 = new Player();
    static public Board board = new Board();

    @Override
    public void start(Stage stage) throws IOException {
        stage.setResizable(false);
        stage.setTitle("Vier Gewinnt");

        SceneManager manager = new SceneManager(stage);
        manager.switchTo("startScreen.fxml");
    }
}
