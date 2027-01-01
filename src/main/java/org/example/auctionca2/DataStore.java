package org.example.auctionca2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class DataStore {

    private static final DataStore INSTANCE = new DataStore();

    public static DataStore get() {
        return INSTANCE;
    }

    // Real
    private final AuctionLinkedList<Bidder> bidders = new AuctionLinkedList<>();
    private final AuctionLinkedList<AuctionLot> auctionLots = new AuctionLinkedList<>();
    private final AuctionLinkedList<Bid> bids = new AuctionLinkedList<>();

    // Show
    private final ObservableList<Bidder> biddersItems = FXCollections.observableArrayList();
    private final ObservableList<AuctionLot> auctionLotItems = FXCollections.observableArrayList();
    private final ObservableList<Bid> bidItems = FXCollections.observableArrayList();

    private int nextLotId = 1;
    private int nextBidderId = 1;

    private DataStore() {
    }

    // ---------- Bid ----------
    public void addBid(Bid c) {
        bids.add(c);
        bidItems.add(c);
    }

    public boolean removeBid(Bid c) {
        bidItems.remove(c);
        return bids.delete(c);
    }

    public AuctionLinkedList<Bid> getBid() { return bids; }
    public ObservableList<Bid> getBidItems() { return bidItems; }

    // ---------- Auction ----------
    public void addArea(AuctionLot a) {
        auctionLots.add(a);
        auctionLotItems.add(a);
    }

    public boolean removeArea(AuctionLot a) {
        auctionLotItems.remove(a);
        return auctionLots.delete(a);
    }

    public AuctionLinkedList<AuctionLot> getAreas() { return auctionLots; }
    public ObservableList<AuctionLot> getAreasItems() { return auctionLotItems; }

    // ---------- Guest ----------

    public Bidder createBidder(String name,String address, String phone, String email) {
        Bidder g = new Bidder(nextBidderId++, name, address, phone, email);
        bidders.add(g);
        biddersItems.add(g);
        return g;
    }

    /** Used by the CSV loader: keeps the saved id and moves the counter past it. */
    public void addBidderWithId(Bidder g) {
        bidders.add(g);
        biddersItems.add(g);
        if (g.getBidderId() >= nextBidderId) nextBidderId = g.getBidderId() + 1;
    }

    public AuctionLinkedList<Bidder> getBidders() { return bidders; }
    public ObservableList<Bidder> getBiddersItems() { return biddersItems; }

    // ---------- Reset (called before loading a CSV) ---------- //claude
    public void clearAll() {
        auctionLots.clear();
        auctionLotItems.clear();
        bidders.clear();
        biddersItems.clear();
        bids.clear();
        bidItems.clear();
        nextBidderId = 1;

    }
}