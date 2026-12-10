package com.example.viergewinnt;

import com.example.viergewinnt.backend.*;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


public class Controller {

    @FXML
    public GridPane fboard;

    private final Circle[][] circles = new Circle[7][6];


    private void makeTurn(int col){
        System.out.println(col);
    }

    @FXML
    public void initialize() {

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {
                Circle slot = new Circle(31, Color.BLACK);
                int finalI = i;
                slot.setOnMouseClicked(event -> makeTurn(finalI));
                fboard.add(slot, i, j);
                circles[i][j] = slot;
            }
        }
    }

}
