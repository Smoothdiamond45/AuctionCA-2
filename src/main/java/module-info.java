module org.example.auctionca2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens org.example.auctionca2 to javafx.fxml, javafx.base;
    exports org.example.auctionca2;
}