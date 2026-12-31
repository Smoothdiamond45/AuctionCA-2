package org.example.auctionca2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class LotDetailsController {
    private AuctionLot selectedLot;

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

    //Stores and displays the selected auction lot
    public void setLot(AuctionLot lot){
        selectedLot = lot;
        detailsLotId.setText(String.valueOf(lot.getLotId()));
        detailLotTitle.setText(lot.getTitle());
        detailsLotType.setText(lot.getType());
        detailsLotYear.setText(String.valueOf(lot.getEstimatedYear()));
        detailGuidePrice.setText(String.valueOf(lot.getGuidePrice()));
        detailsBidStatus.setText(lot.getStatus());
        detailsDescriptionArea.setText(lot.getDescription());
        detailsDescriptionArea.setEditable(false);
    }
}