package com.example.ca1;

public class FunkyList<F> {
    public FunkyNode<F> head = null;

    //Add element to head of list
    //When we add a new booking, plot, campsite ect
    public void addElement(F e) {
        FunkyNode<F> fn = new FunkyNode<>();
        fn.setContents(e);
        fn.next = head;
        //links next to what head used to be before we added the new node
        head = fn;
        //new node is now the head
    }

    //Empty list
    public void clear() {
        head = null;
    }

    //Inner node class
    class FunkyNode<N> {
        public FunkyNode<N> next = null;
        private N contents;

        public N getContents() {
            return contents;
        }

        public void setContents(N c) {
            contents = c;
        }
    }
}