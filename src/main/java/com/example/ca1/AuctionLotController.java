package com.example.ca1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class AuctionLotController {
    @FXML private TextField lotId;
    @FXML private TextField title;
    @FXML private TextField description;
    @FXML private TextField type;
    @FXML private TextField yearOfOrigin;
    @FXML private TextField guidePrice;
    //just an image for the photo???
    @FXML private TextField photoUrl;
    @FXML private TextField status;
    //want this to be a date
    @FXML private TextField saleDateTime;
    @FXML private TextField finalPrice;
    @FXML private Button backtoMain;
    @FXML private Button saveAuctionLot;

    private Stage stage1;

    @FXML
    public void returnMenu(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 608, 511);
        stage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage1.setScene(scene);
        stage1.show();
    }

    @FXML
    public void handleSaveAuctionLot(ActionEvent event) throws IOException {
        String lotId = lotId.getText();
        String title = title.getText();
        String description = description.getText();
        int yearOfOrigin = yearOfOrigin.getText();
        double guidePrice = guidePrice.getText();
        String phototUrl = photoUrl.getText();
        String status = status.getText;
        //want them to be dates not strings
        String saleDateTime = saleDateTime.getText();
        Double finalPrice = finalPrice.getText();

        if (lotId.isEmpty() || title.isEmpty()) {
            System.out.println("Please fill in the required fields!");
            return;
        }

        AuctionLot newAuctionLot = new AuctionLot(lotId, title, description, yearOfOrigin, guidePrice,
                photoUrl, status, saleDateTime, finalPrice);
        MainApplication.auctionLotList.addElement(newAuctionLot);

        System.out.println("Successfully saved auction lot: " + lotId + " " + title);

        returnMenu(event);
    }
}