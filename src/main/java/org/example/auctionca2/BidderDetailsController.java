package org.example.auctionca2;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDateTime;


public class BidderDetailsController {
    public Bidder selectedBidder; //stores the bidder seclected by the user
    @FXML
    private Label bidderIdLabel;
    @FXML
    private Label bidderNameLabel;
    @FXML
    private TextField editnameBid;
    @FXML
    private Label bidderAddressLabel;
    @FXML
    private TextField editAddressBid;
    @FXML
    private Label bidderPhoneLabel;
    @FXML
    private TextField editPhoneBidder;
    @FXML
    private Label bidderEmailLabel;
    @FXML
    private TextField editEmailBid;
    //Table that displays all bids made by the bidder
    @FXML
    private TableView<Bid> bidderHistoryTable;
    //Columns for the bidder's bid history
    @FXML
    private TableColumn<Bid, Integer> bidderHistoryID;
    @FXML
    private TableColumn<Bid, Integer> bidderHistoryLot;
    @FXML
    private TableColumn<Bid, Double> bidderHistoryAmount;
    @FXML
    private TableColumn<Bid, LocalDateTime> bidderHistoryDate;

    //Runs automatically when bidderDetails.fxml is loaded
    @FXML
    private void initialize() {
        bidderHistoryID.setCellValueFactory(new PropertyValueFactory<>("bidId"));
        bidderHistoryLot.setCellValueFactory(new PropertyValueFactory<>("lotId"));
        bidderHistoryAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        bidderHistoryDate.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
    }
    public void saveBidder(ActionEvent event ) {
        String gName = editnameBid.getText().trim();
        String gAddress = editAddressBid.getText().trim();
        String gPhone = editPhoneBidder.getText().trim();
        String gEmail = editEmailBid.getText().trim();


        if (gName.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter your name.");
            return;
        }
        if (gAddress.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter an address.");
            return;
        }
        if (!gPhone.matches("\\d{10}")) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Phone number must be exactly 10 digits.");
            return;
        }
        if (!gEmail.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a valid email address.");
            return;
        }
        Bidder g = DataStore.get().createBidder(gName,gAddress, gPhone, gEmail);
        showAlert(Alert.AlertType.INFORMATION, "Bidder Saved", "Bidder ID: " + g.getBidderId());
        clearEverything(event);

    }
    public void clearEverything(ActionEvent event) {
        editnameBid.clear();
        editEmailBid.clear();
        editPhoneBidder.clear();
        editAddressBid.clear();
    }

    //display the selected bidder
    public void setBidder(Bidder bidder) {//stores+displays the selected bidder
        selectedBidder=bidder;
        bidderIdLabel.setText(String.valueOf(bidder.getBidderId()));//the bidders personal info
        bidderNameLabel.setText(bidder.getName());
        bidderAddressLabel.setText(bidder.getAddress());
        bidderPhoneLabel.setText(bidder.getPhone());
        bidderEmailLabel.setText(bidder.getEmail());
        displayBids();
    }
    private void displayBids() {
        bidderHistoryTable.getItems().clear();
        for (Bid bid : HelloApplication.bids) {
            if (bid.getBidderId() == selectedBidder.getBidderId()) {
                bidderHistoryTable.getItems().add(bid);
            }
        }
    }

    public void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

