//stores every bid that is made on an auction lot
// connects  1. the auction lot receving the bid.
// 2. the bidder making the bid
// 3. the amount and date of the bid

package org.example.auctionca2;
import java.time.LocalDateTime;

public class Bid {
    private int bidId;
    private int lotId;
    private int bidderId;
    private double amount;
    private LocalDateTime dateTime;



    // Constructor
    public Bid(int bidId, int lotId, int bidderId, double amount, LocalDateTime dateTime) {

        this.bidId = bidId;
        this.lotId = lotId;
        this.bidderId = bidderId;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    // Getters and setters
    public int getBidId(){
        return bidId;
    }
    public void setBidId(int bidId){
        this.bidId =bidId;
    }
    public int getLotId(){
        return lotId;
    }
    public void setLotId(int lotId){
        this.lotId =lotId;
    }
    public int getBidderId(){
        return bidderId;
    }
    public void setBidderId(int bidderId){
        this.bidderId =bidderId;
    }
    public double getAmount(){
        return amount;
    }

    public void setAmount(double amount){
        this.amount=amount;
    }
    public LocalDateTime getDateTime(){
        return dateTime;
    }
    public void setDateTime(LocalDateTime dateTime){
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "Bid " + bidId + "  €" + amount;
    }
}

