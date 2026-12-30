package com.example.ca1;

public class Bid {
    private String bidId;
    private String bidderId;
    private String lotId;
    private double amount;
    //can we use date here instead of string??
    private String dateTime;
    private boolean winning;
    private boolean withdrawn;


    public Bid(String bidId, String bidderId, String lotId,
                   double amount, String dateTime, boolean winning, boolean withdrawn) {
        this.bidId = bidId;
        this.bidderId = bidderId;
        this.lotId = lotId;
        this.amount = amount;
        this.dateTime = dateTime;
        this.winning = winning;
        this.withdrawn = withdrawn;
    }

    public String getBidId() { return bidId; }
    public String getBidderId() { return bidderId; }
    public String getLotId() { return lotId; }
    public Double amount() { return amount; }
    public String getDateTime() { return dateTime; }
    public boolean isWinning() { return winning; }
    public boolean isWithdrawn() { return withdrawn; }

//    @Override
//    public String toString() {
//        return "Guest: " + guestId
//                + " | Area: " + areaId
//                + " | " + start + " to " + end
//                + " | Type: " + type
//                + " | Guests: " + guests
//                + " | Budget: " + budget
//                + " | Electricity: " + (electricity ? "Yes" : "No");
//    }
}