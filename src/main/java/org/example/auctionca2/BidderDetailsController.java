package org.example.auctionca2;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDateTime;


public class BidderDetailsController {
    public Bidder selectedBidder; //stores the bidder seclected by the user
    @FXML
    private Label bidderIdLabel;
    @FXML
    private Label bidderNameLabel;
    @FXML
    private Label bidderAddressLabel;
    @FXML
    private Label bidderPhoneLabel;
    @FXML
    private Label bidderEmailLabel;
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
    public void editBidder(){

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
    private void displayBids(){//displays the bidders bid history
        bidderHistoryTable.getItems().clear(); //clears the duplicates
    AuctionLinkedList<Bid>.auctionNode<Bid>temp=HelloApplication.bids.head; //starts at the first node in the linked list
        while(temp!=null){
            Bid bid =temp.getContents(); //bid in the first node
            if(bid.getBidderId()==selectedBidder.getBidderId()){
                bidderHistoryTable.getItems().add(bid);
            }
            temp=temp.next; //moves to the next node

        }
    }
}

