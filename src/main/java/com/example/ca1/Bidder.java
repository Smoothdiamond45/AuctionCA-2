package com.example.ca1;

public class Bidder {
    private String bidderId;
    private String fullName;
    private String address;
    private String phone;
    private String email;

    public Bidder(String bidderId, String fullName, String address,
                  String phone, String email) {
        this.bidderId = bidderId;
        this.fullName = fullName;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    public String getBidderId() { return bidderId; }
    public String getFullName() { return fullName; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }


    @Override
    public String toString() {
        return "Bidder ID: " + bidderId
                + " | Full Name: " + fullName
                + " | Address: " + address
                + " | Phone: " + phone
                + " | Email: " + email;
    }
}