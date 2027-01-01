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

    private DataStore() {
    }

    // ---------- Bidder ----------
    public void addBidder(Bidder c) {
        bidders.add(c);
        biddersItems.add(c);
    }

    public boolean removeCampsite(Bidder c) {
        biddersItems.remove(c);
        return bidders.delete(c);
    }

    public AuctionLinkedList<Bidder> getBidders() { return bidders; }
    public ObservableList<Bidder> getBiddersItems() { return biddersItems; }

    // ---------- Area ----------
    public void addArea(Area a) {
        areas.add(a);
        areasItems.add(a);
    }

    public boolean removeArea(Area a) {
        areasItems.remove(a);
        return areas.delete(a);
    }

    public CustomLinkedList<Area> getAreas() { return areas; }
    public ObservableList<Area> getAreasItems() { return areasItems; }

    // ---------- Guest ----------

    public Guest createGuest(String name, LocalDate dob, String address, String phone, String email) {
        Guest g = new Guest(nextGuestId++, name, dob, address, phone, email);
        guests.add(g);
        guestItems.add(g);
        return g;
    }

    /** Used by the CSV loader: keeps the saved id and moves the counter past it. */
    public void addGuestWithId(Guest g) {
        guests.add(g);
        guestItems.add(g);
        if (g.getId() >= nextGuestId) nextGuestId = g.getId() + 1;
    }

    public Guest findGuestById(int id) {
        return guests.find(g -> g.getId() == id);
    }

    public CustomLinkedList<Guest> getGuests() { return guests; }
    public ObservableList<Guest> getGuestItems() { return guestItems; }

    // ---------- Reset (called before loading a CSV) ---------- //claude
    public void clearAll() {
        campsites.clear();
        areas.clear();
        guests.clear();
        biddersItems.clear();
        areasItems.clear();
        guestItems.clear();
        nextGuestId = 1;
    }
}