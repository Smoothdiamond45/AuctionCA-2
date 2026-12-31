package org.example.auctionca2;


import java.time.LocalDate;
import java.time.LocalDateTime;

public class AuctionLot {
    private int lotId;
    private String title;
    private String description;
    private String type;
    private int estimatedYear;
    private LocalDate dateOfOrigin;
    private double guidePrice;
    private String imageUrl;
    private String status;
    private LocalDateTime saleDateTime;
    private double finalSalePrice;

    //constructor
    public AuctionLot(int lotId, String title,String description, String type,int estimatedYear,LocalDate dateOfOrigin,double guidePrice,String imageUrl) {
       this.lotId = lotId;
       this.title = title;
       this.description = description;
       this.type = type;
       this.estimatedYear = estimatedYear;
       this.dateOfOrigin = dateOfOrigin;
       this.guidePrice = guidePrice;
       this.imageUrl = imageUrl;
       this.status = "Unsold";
       this.saleDateTime = null;
       this.finalSalePrice = 0.0;
    }
//Getters and setters
    public int getLotId() {
        return lotId;
    }

    public void setLotId(int lotId) {
        this.lotId = lotId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getDateOfOrigin() {
        return dateOfOrigin;
    }

    public void setDateOfOrigin(LocalDate dateOfOrigin) {
        this.dateOfOrigin = dateOfOrigin;
    }

    public String getImageURL() {
        return imageUrl;
    }

    public void setImageURL(String imageURL) {
        this.imageUrl = imageURL;
    }

    public LocalDateTime getSaleDateTime() {
        return saleDateTime;
    }

    public void setSaleDateTime(LocalDateTime saleDateTime) {
        this.saleDateTime = saleDateTime;
    }

    public double getFinalSalePrice() {
        return finalSalePrice;
    }

    public void setFinalSalePrice(double finalSalePrice) {
        this.finalSalePrice = finalSalePrice;
    }

    public int getEstimatedYear(){
        return estimatedYear;
    }
    public void setEstimatedYear(int estimatedYear) {
        this.estimatedYear=estimatedYear;
    }
    public double getGuidePrice(){
        return guidePrice;
    }
    public void setGuidePrice(double guidePrice){
        this.guidePrice=guidePrice;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }


    @Override
    public String toString() {
        return lotId+" " + title;
    }
}