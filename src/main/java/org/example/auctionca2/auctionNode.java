package org.example.auctionca2;


public class auctionNode<T> {
    T data;
    auctionNode<T> next;

    public auctionNode(T data) {
        this.data = data;
        this.next = null;
    }
}