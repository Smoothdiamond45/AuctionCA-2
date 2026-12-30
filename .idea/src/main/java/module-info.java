module org.example.auctionca2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.auctionca2 to javafx.fxml;
    exports org.example.auctionca2;
}