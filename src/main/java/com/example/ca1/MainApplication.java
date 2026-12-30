package com.example.ca1;

import javafx.application.Application;
//import tells java to use a pre-built tool that is from somewhere else (JavaFX library)
//javafx.application.Application is the template class provided by JavaFX for building desktop GUI applications like the scene builder ones
import javafx.fxml.FXMLLoader;
//FXMLLoader tool is used to load and open .fxml scene builder files when switching pages
import javafx.scene.Scene;
//Scenes are the scene builder files
import javafx.stage.Stage;
//Stage represents the actual scene builder windows
import java.io.IOException;
//IOException (Input/Output Exception) its java's error type for input/output problems, like when loading an FXML file fails
//needed because the app loads .fxml files (main-view.fxml and campsite/booking.fxml) from disk
//if an .fxml files is missing, has a spelling error in its name, or cannot be opened, java throws an IOException instead of refusing to compile

public class MainApplication extends Application {
    //in JavaFX, every scene builder project needs a main starting class
    //putting in extends Application, tells java that this class is a GUI application

    public static FunkyList<Bid> bidList = new FunkyList<>();
    public static FunkyList<Bidder> bidderList = new FunkyList<>();
    public static FunkyList<AuctionLot> auctionLotList = new FunkyList<>();
    //public means other classes can access them
    //static means these lists belong to the MainApplication class itself,

    @Override
    public void start(Stage stage) throws IOException {
        //when the user runs the project, JavaFX looks for this method and runs it first
        //stage represents the scene builder application window that pops up on the users screen
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("mainView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 608, 511);
        //FXMLLoader reads the main-view.fxml file and turns it into buttons, labels, images for the user to see and use
        //Scene represents the actual content inside the window, with size of 608 pixels wide by 511 pixels high
        stage.setScene(scene);
        stage.show();
        //stage.setScene(scene) puts the loaded home screen into the window
        //stage.show() displays the window on the user's screen
    }
}