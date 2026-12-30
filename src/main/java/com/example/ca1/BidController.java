package com.example.ca1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class BidController {
    @FXML private TextField bidId;
    @FXML private TextField bidderId;
    @FXML private TextField lotId;
    @FXML private TextField amount;
    @FXML private TextField dateTime;

    @FXML private CheckBox WinningCheck;
    @FXML private CheckBox WithdrawCheck;

//    @FXML private TextArea bookingsDisplayArea;

    @FXML private Button backtoMain;
    @FXML private Button saveBid;
//    @FXML private Button showBookings;
//    @FXML private Button cancelBooking;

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
    public void handleSaveBid(ActionEvent event) throws IOException {
        String bidId = bidId.getText();
        String bidderId = bidderId.getText();
        String lotId = lotId.getText();
        Double amount = amount.getText();

        if (bidId.isEmpty() || bidderId.isEmpty() || lotId.isEmpty()) {
            System.out.println("Please fill in the required fields!");
            return;
        }

        boolean winning = winningCheck != null && winningCheck.isSelected();
        boolean withdrawn = withdrawnCheck != null && withdrawnCheck.isSelected();

        Bid newBid = new Bid(
                bidId,
                bidderId,
                lotId,
                amount,
                winning,
                withdrawn
        );
        MainApplication.bidList.addElement(newBid);

        System.out.println("Successfully saved bid for bidder: " + bidderId);

        returnMenu(event);
    }

//    @FXML
//    public void handleShowBookings(ActionEvent event) {
//
//        StringBuilder sb = new StringBuilder();
//        var temp = MainApplication.bookingList.head;
//        while (temp != null) {
//            Booking b = temp.getContents();
//            sb.append(b.toString()).append("\n");
//            temp = temp.next;
//        }
//
//        bookingsDisplayArea.setText(sb.length() == 0 ? "No bookings found." : sb.toString());
//    }
}