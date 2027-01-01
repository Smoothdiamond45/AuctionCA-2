// This controller allows you to see the auction lot and see the view its information and bid history

package org.example.auctionca2;
//imports the javaFX needed for the controller
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDateTime; //the date and time of the bid
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class LotDetailsController {
    private AuctionLot selectedLot; //stores teh auction lot selected by the user

    //connects teh fx:id's in lotDetails.fxml
    @FXML
    private Label detailsLotId;
    @FXML
    private Label detailLotTitle;
    @FXML
    private Label detailsLotType;
    @FXML
    private Label detailsLotYear;
    @FXML
    private Label detailGuidePrice;
    @FXML
    private Label detailsBidStatus;
    @FXML
    private TextArea detailsDescriptionArea;
    //Bid history table(stores and displays lot)
    @FXML
    private TableView<Bid> lotBidHistory;
    @FXML
    private TableColumn<Bid,Integer> bidIdColumn;
    @FXML
    private TableColumn<Bid,Integer> bidderColumn; // displays id of the bidder who places the bid
    @FXML
    private TableColumn<Bid,Double> bidAmountColumn;
    @FXML
    private TableColumn<Bid,LocalDateTime> datTimeColumn; //the date and time the bid was placed


    //Stores and displays the selected auction lot
    public void setLot(AuctionLot lot){
        selectedLot=lot; // stores the lot from HelloController
        detailsLotId.setText(String.valueOf(lot.getLotId())); //converts the id to a sting
        detailLotTitle.setText(lot.getTitle());
        detailsLotType.setText(lot.getType());
        detailsLotYear.setText(String.valueOf(lot.getEstimatedYear())); //converts to sting and displays it
        detailGuidePrice.setText(String.valueOf(lot.getGuidePrice()));
        detailsBidStatus.setText(lot.getStatus()); //displays current status of the lot
        detailsDescriptionArea.setText(lot.getDescription());
        detailsDescriptionArea.setEditable(false); //the user cannot edit the description of the lot
       // displayBids();
    }
    @FXML
    private void initialize(){
        //Displays the bid information in the table
        bidIdColumn.setCellValueFactory(new PropertyValueFactory<>("bidId")); //gets the bid id using getBidId()
        bidderColumn.setCellValueFactory(new PropertyValueFactory<>("bidderId"));
        bidAmountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        datTimeColumn.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
    }
    //Displays all bids belonging to the selected auction lot
  /*  private void displayBids(){
        lotBidHistory.getItems().clear(); //prevents any duplicate bids
        AuctionLinkedList<Bid>.AuctionNode<Bid> temp=HelloApplication.bids.head; //starts at the first node of the linked list of the bids
        while(temp!= null){
            Bid bid =temp.getContents(); //gets the bid in the first node
            //Checks if the bid belongs to the selected lot
            if(bid.getLotId()==selectedLot.getLotId()){
                lotBidHistory.getItems().add(bid); //gets the matching bid to the history bid table
            }
            temp=temp.next; //moves to the next node in the linked list
        }
    }
    //Opens the details of the bidder who placed the selected bid
    @FXML
    private void viewBidder() throws IOException {
        Bid selectedBid=lotBidHistory.getSelectionModel().getSelectedItem();//Retrieves the bid selected by the user
        if(selectedBid != null){//Checks that a bid has been selected
            //Starts at the first node in the bidders linked list
            AuctionLinkedList<Bidder>.AuctionNode<Bidder> temp=HelloApplication.bidders.head;
            //Loops through all the bidders
            while(temp != null){
                Bidder bidder = temp.getContents();//Retrieves the bidder stored inside the node
                if(bidder.getBidderId() == selectedBid.getBidderId()){  //Checks if this bidder placed the selected bid
                    //Loads the bidder details FXML file
                    FXMLLoader loader = new FXMLLoader(
                            HelloApplication.class.getResource(
                                    "bidderDetails.fxml"));
                    Scene scene = new Scene(loader.load());
                    BidderDetailsController controller =loader.getController();//Retrieves the bidder details controller
                    controller.setBidder(bidder);//Passes the matching bidder to the controller
                    //Creates and displays the bidder details window
                    Stage stage = new Stage();
                    stage.setTitle("Bidder Details");
                    stage.setScene(scene);
                    stage.show();
                    //Stops the method once the bidder is found
                    return;
                }
                temp = temp.next;//Moves to the next bidder
            }
        }
    }*/
}