package org.example.auctionca2;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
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
        displayLots(); //displays all auction lots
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
        displayLots();
        //Clear the form
        clearAddLot();
    }

    //Displays all auction lots from the linked list
    private void displayLots(){
        auctionLotTable.getItems().clear();
        AuctionLinkedList<AuctionLot>.auctionNode<AuctionLot> temp =HelloApplication.auctionLots.head;
        while(temp != null){
            auctionLotTable.getItems().add(temp.getContents());
            temp = temp.next;
        }
    }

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
}