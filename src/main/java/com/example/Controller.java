package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField txtChar;

    @FXML
    private Label value;

    @FXML
    void onCalculateClick(ActionEvent event) {
        String input = txtChar.getText().trim();

        if (input.isEmpty()) {
            value.setText("Үсэг оруулна уу");
            return;
        }

        value.setText(input.toUpperCase());
    }

}