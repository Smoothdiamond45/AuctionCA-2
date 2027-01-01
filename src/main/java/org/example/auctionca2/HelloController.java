package org.example.auctionca2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

//stores the entered details- the main auction information system window
public class HelloController {

    @FXML
    private TextField lotSearchField;
    @FXML
    private TextField auctionTitle;
    @FXML
    private ComboBox<String> auctionType;
    @FXML
    private TextField auctionYear;
    @FXML
    private TextArea auctionDescription;
    @FXML
    private TextField auctionGuidePrice;
    @FXML
    private TextField auctionImage;
    //Auction lot table
    @FXML
    private TableView<AuctionLot> auctionLotTable;
    @FXML
    private TableColumn<AuctionLot,Integer>lotIdColumn;
    @FXML
    private TableColumn<AuctionLot,String> lotTitleColmun;
    @FXML
    private TableColumn<AuctionLot,String>lotTypeColumn;
    @FXML
    private TableColumn<AuctionLot,Integer> lotYearColumn;
    @FXML
    private TableColumn<AuctionLot,Double>lotGuidePriceColumn;
    @FXML
    private TableColumn<AuctionLot,String>lotStatusColumn;
    //Add Bidder form
    @FXML
    private TextField nameTextField;
    @FXML
    private TextArea addressTextField;
    @FXML
    private TextField phoneTextField;
    @FXML
    private TextField emailTextField;
    //Table that displays all bidders
    @FXML
    private TableView<Bidder> bidderTable;
    //Columns that display the bidder's information
    @FXML
    private TableColumn<Bidder,Integer> bidderIdColumn;
    @FXML
    private TableColumn<Bidder,String> bidderNameColumn;
    @FXML
    private TableColumn<Bidder,String> biddderAddressColumn;
    @FXML
    private TableColumn<Bidder,String> bidderPhoneColumn;
    @FXML
    private TableColumn<Bidder,String> bidderEmailColumn;
    @FXML

    private void initialize() { //runs automatically
        auctionType.getItems().addAll(  //populates the dropdown menu-auction types
                "Antiques",
                "Furniture",
                "Art",
                "Jewellery",
                "Collectibles",
                "Other"
        );
        //Displays the information in the table
        lotIdColumn.setCellValueFactory(new PropertyValueFactory<>("lotId")); // gets the lot id using the getlotid()
        lotTitleColmun.setCellValueFactory(new PropertyValueFactory<>("title"));
        lotTypeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        lotYearColumn.setCellValueFactory(new PropertyValueFactory<>("estimatedYear"));
        lotGuidePriceColumn.setCellValueFactory(new PropertyValueFactory<>("guidePrice"));
        lotStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
       // displayLots(); //displays all auction lots
        //Connects the bidder table columns to the getters in Bidder.java
        bidderIdColumn.setCellValueFactory(new PropertyValueFactory<>("bidderId"));
        bidderNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        biddderAddressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        bidderPhoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        bidderEmailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
//Displays all existing bidders when the application loads
      //  displayBidders();
    }

    @FXML
    private void clearLotButton() {
        lotSearchField.clear();
    }

    @FXML
    private void clearAddLot() {  //clears the form
        auctionTitle.clear();
        auctionDescription.clear();
        auctionType.getSelectionModel().clearSelection();
        auctionYear.clear();
        auctionGuidePrice.clear();
        auctionImage.clear();
    }

    //To save the lot information
    @FXML
    private void saveLot() {
        //info entered by the user
        String description = auctionDescription.getText();
        String type = auctionType.getValue();
        int year = Integer.parseInt(auctionYear.getText());
        String title = auctionTitle.getText();
        double guidePrice = Double.parseDouble(auctionGuidePrice.getText());
        String imageURL = auctionImage.getText();

        //create the object
        AuctionLot newLot = new AuctionLot(
                HelloApplication.nextLotId,
                title, description, type, year,
                null, guidePrice, imageURL
        );
        //adds to the linked list
        HelloApplication.auctionLots.addElement(newLot);
        HelloApplication.nextLotId++; //adds 1 each lot
        System.out.println("Auction Lot Added");
        System.out.println(newLot);
        //Refresh the table
       // displayLots();
        //Clear the form
        clearAddLot();
    }

    //Displays all auction lots from the linked list
  /*  private void displayLots(){
        auctionLotTable.getItems().clear();
        AuctionLinkedList<AuctionLot>.AuctionNode<AuctionLot> temp =HelloApplication.auctionLots.head;
        while(temp != null){
            auctionLotTable.getItems().add(temp.getContents());
            temp = temp.next;
        }
    }*/

    //Opens the selected auction lot
    @FXML
    private void viewLot() throws IOException {
        AuctionLot selectedLot =auctionLotTable.getSelectionModel().getSelectedItem();
        if(selectedLot != null){
            FXMLLoader loader =new FXMLLoader(
                    HelloApplication.class.getResource("lotDetails.fxml"));
            Scene scene =new Scene(loader.load());
            LotDetailsController controller= loader.getController();
            controller.setLot(selectedLot);
            Stage stage= new Stage();
            stage.setTitle("Auction Lot Details");
            stage.setScene(scene);
            stage.show();
        }
    }
    //Saves the bidder information entered by the user
    @FXML
    private void saveBidder(){
        //Retrieves the information entered into the form
        String name = nameTextField.getText();
        String address = addressTextField.getText();
        String phone = phoneTextField.getText();
        String email = emailTextField.getText();
        //Creates a new Bidder object
        Bidder newBidder = new Bidder(HelloApplication.nextBidderId,name,address,phone,email
        );
        HelloApplication.bidders.addElement(newBidder); //Adds the bidder to the custom linked list
        HelloApplication.nextBidderId++; //Increases the ID by 1 for the next bidder
        System.out.println("Bidder Added");
        System.out.println(newBidder);
       // displayBidders();//Refreshes the bidder table
        clearAddBidder(); //Clears the Add Bidder form
    }
    //Displays all bidders from the custom linked list
  /*  private void displayBidders(){
        bidderTable.getItems().clear();//clears duplicates
        //Starts at the first node in the bidders linked list
        AuctionLinkedList<Bidder>.AuctionNode<Bidder> temp =HelloApplication.bidders.head;
        while(temp!= null){
            bidderTable.getItems().add(temp.getContents()); //Retrieves the bidder and adds it to the table
            temp=temp.next;
        }
    }*/
    //Clears all fields in the Add Bidder form
    @FXML
    private void clearAddBidder(){
        nameTextField.clear();
        addressTextField.clear();
        phoneTextField.clear();
        emailTextField.clear();
    }
    public void saveCsv(ActionEvent event) { MenuActions.save(); }
    public void loadCsv(ActionEvent event) { MenuActions.load(); }
    public void resetData(ActionEvent event) { MenuActions.reset(); }
}