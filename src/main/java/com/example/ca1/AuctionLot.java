package com.example.ca1;

public class AuctionLot {
    private String lotId;
    private String title;
    private String description;
    private String type;
    private int yearOfOrigin;
    private double guidePrice;
    private String photoUrl;
    private String status;
    //want these two to be dates not strings
    private String saleDateTime;
    private String finalPrice;

    public AuctionLot(String lotId, String title, String description, String type,
                    int yearOfOrigin, double guidePrice, String photoUrl,
                      String status, String saleDateTime, String finalPrice) {
        this.lotId = lotId;
        this.title = title;
        this.description = description;
        this.type = type;
        this.yearOfOrigin = yearOfOrigin;
        this.guidePrice = guidePrice;
        this.photoUrl = photoUrl;
        this.status = status;
        this.saleDateTime = saleDateTime;
        this.finalPrice = finalPrice;
    }

    public String getLotId() { return lotId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getType() { return type; }
    public int getYearOfOrigin() { return yearOfOrigin; }
    public double getGuidePrice() { return guidePrice; }
    public String getPhotoUrl() { return photoUrl; }
    public String getStatus() { return status; }
    public String getSaleDateTime() { return saleDateTime; }
    public String getFinalPrice() { return finalPrice; }

    @Override
    public String toString() {
        return lotId + " (" + title + ") - Status: " + status;
    }
}