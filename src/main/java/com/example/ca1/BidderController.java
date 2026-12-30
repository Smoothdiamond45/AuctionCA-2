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

public class BidderController {
    @FXML private TextField bidderId;
    @FXML private TextField fullName;
    @FXML private TextField address;
    @FXML private TextField phone;
    @FXML private TextField email;

    @FXML private Button backtoMain;
    @FXML private Button saveBidder;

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
    public void handleSaveBidder(ActionEvent event) throws IOException {
        String bidderId = bidderId.getText();
        String FullName = fullName.getText();
        String Address = address.getText();
        String Phone = phone.getText();
        String Email = email.getText();

        if (bidderId.isEmpty() || fullName.isEmpty()) {
            System.out.println("Please fill in the required fields!");
            return;
        }

        var temp = MainApplication.bidderList.head;
        while (temp != null) {
            Bidder existing = temp.getContents();
            if (existing.getBidderId().equals(bidderId)) {
                System.out.println("A bidder with this ID already exists!");
                return;
            }
            temp = temp.next;
        }

        Bidder newBidder = new Bidder(bidderId, fullName);
        MainApplication.bidderList.addElement(newBidder);

        System.out.println("Successfully saved bidder: " + fullName);

        returnMenu(event);
    }
}