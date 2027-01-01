//A generic linked list to store auction lots, bidders and bids
package org.example.auctionca2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Predicate;

public class AuctionLinkedList<T> implements Iterable<T>{

    private AuctionNode<T> head = null;
    private AuctionNode<T> tail = null;
    private int size;


    static class AuctionNode<N> {
        N data;
        AuctionNode<N> next;

        AuctionNode() {}

        AuctionNode(N data) {
            this.data = data;
        }
    }

    public AuctionLinkedList(){
        head = null;
        tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private AuctionNode<T> nodeAt(int index) {
        AuctionNode<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }
    }

    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).data;
    }

    public int indexOf(T data) {
        int i = 0;
        for (AuctionNode<T> current = head; current != null; current = current.next) {
            if (Objects.equals(current.data, data)) return i;
            i++;
        }
        return -1;
    }

    public boolean contains(T data) {
        return indexOf(data) >= 0;
    }

    public T find(Predicate<T> test) {
        for (AuctionNode<T> current = head; current != null; current = current.next) {
            if (test.test(current.data)) return current.data;
        }
        return null;
    }

    //Add a new object to the linked list
    public void addElement(T c){
        AuctionNode<T> cn = new AuctionNode<>();
        cn.next = head;
        head = cn;
    }

    public void add(T data) {
        AuctionNode<T> newNode = new AuctionNode<T>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    public void addFirst(T data) {
        AuctionNode<T> newNode = new AuctionNode<>(data);
        newNode.next = head;
        head = newNode;
        if (tail == null) tail = newNode;   // list was empty, so the new node is also the last
        size++;
    }

    public void addAt(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }
        if (index == 0) {
            addFirst(data);
            return;
        }
        if (index == size) {
            add(data);
            return;
        }

        AuctionNode<T> before = nodeAt(index - 1);
        AuctionNode<T> newNode = new AuctionNode<>(data);
        newNode.next = before.next;     // 1. new node points at what used to follow "before"
        before.next = newNode;          // 2. "before" now points at the new node
        size++;
    }

    public T set(int index, T data) {
        checkIndex(index);
        AuctionNode<T> node = nodeAt(index);
        T old = node.data;
        node.data = data;
        return old;
    }

    public boolean delete(T data) {
        AuctionNode<T> previous = null;
        AuctionNode<T> current = head;
        while (current != null) {
            if (Objects.equals(current.data, data)) {
                unlink(previous, current);
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public void deleteAt(int index) {
        checkIndex(index);
        AuctionNode<T> previous = (index == 0) ? null : nodeAt(index - 1);
        AuctionNode<T> current = (previous == null) ? head : previous.next;
        unlink(previous, current);
    }

    private void unlink(AuctionNode<T> previous, AuctionNode<T> current) {
        if (previous == null) head = current.next;   // removing the first node
        else previous.next = current.next;
        if (current == tail) tail = previous;        // removing the last node
        size--;
    }
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    //Get the last object in the linked list
    public T getLastElement() {
        return (tail == null) ? null : tail.data;
    }
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private AuctionNode<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) throw new NoSuchElementException();
                T value = current.data;
                current = current.next;
                return value;
            }
        };
    }

    //Node class
    class auctionNode<N>{
        public AuctionNode<N> next = null;
        public N data;

    }

}
