//A generic linked list to store auction lots, bidders and bids
package org.example.auctionca2;

public class AuctionLinkedList<T>{

    public auctionNode<T> head = null;
    //Add a new object to the linked list
    public void addElement(T c){
        auctionNode<T> cn = new auctionNode<>();
        cn.setContents(c);
        cn.next = head;
        head = cn;
    }
    //Empty the list
    public void clear(){
        head =null;
    }

    //Get the last object in the linked list
    public T getLastElement(){
        auctionNode<T> temp = head;
        if(temp == null){
            return null;
        }
        while(temp.next != null){
            temp = temp.next;
        }
        return temp.getContents();
    }

    //Node class
    class auctionNode<N>{
        public auctionNode<N> next = null;
        private N contents;
        public N getContents(){
            return contents;
        }
        public void setContents(N c){
            contents = c;
        }
    }
}
