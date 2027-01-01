package org.example.auctionca2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    //the linked list to store all the auction lots     -- static allows other controller's to use the same list
    public static AuctionLinkedList<AuctionLot> auctionLots=new AuctionLinkedList<>();
    //list stores the budders
    public static AuctionLinkedList<Bidder>bidders=new AuctionLinkedList<>();
    //linked list that stores all the bids
    public static AuctionLinkedList<Bid>bids=new AuctionLinkedList<>();

    public static int nextLotId = 1;
    public static int nextBidderId=1; //unique for each
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("mainView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Auction Information System");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
