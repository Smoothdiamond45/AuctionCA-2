package org.example.auctionca2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField lotSearchField;

    @FXML
    private void clearLotButton(){
        lotSearchField.clear();
    }
}
