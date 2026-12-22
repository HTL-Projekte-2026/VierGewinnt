package com.example.viergewinnt;

import com.example.viergewinnt.backend.Board;
import com.example.viergewinnt.backend.Player;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;


public class Controller implements IManageScene {
    SceneManager sm;

    @FXML
    public GridPane fboard; // javafx board

    private final Circle[][] circles = new Circle[7][6];// circle elements

    // get all objects from Application
    Board board = Application.board;
    Player player1 = Application.p1;
    Player player2 = Application.p2;

    Player accPlayer; // player on turn

    @FXML
    public void initialize() {
        // fill grid fboard
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {
                Circle slot = new Circle(31);
                int finalI = i;
                slot.setOnMouseClicked(event -> makeTurn(finalI));
                fboard.add(slot, i, 6 - j);
                circles[i][j] = slot;
            }
        }
        accPlayer = player1;
    }

    private void makeTurn(int col) {
        board.addStone(accPlayer.getStone(), col);
        if (board.hasWinner()) {
            endGame();
            return;
        }
        if (accPlayer.isStartPlayer()) accPlayer = player2;
        else accPlayer = player1;
        updateBoard();
    }

    private void endGame() {
        accPlayer.winner();
        updateBoard();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {
                circles[i][j].setOnMouseClicked(null);
            }
        }
    }

    private void updateBoard() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {
                circles[i][j].getStyleClass().setAll(board.getSlot(i, j).css);
            }
        }
    }

    @Override
    public void setSceneManager(SceneManager sm) {
        this.sm = sm;
    }
}
