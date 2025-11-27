package com.example;

public class CustomStack {
    private Node top; 
  
    private class Node {
        LoanOperation data;
        Node next;

        public Node(LoanOperation data) {
            this.data = data;
            this.next = null;
        }
    }

    
    public void push(LoanOperation operation) {
        Node newNode = new Node(operation);
        newNode.next = top; 
        top = newNode;    
    }


    public LoanOperation pop() {
        if (isEmpty()) {
            return null;
        }
        LoanOperation deletedData = top.data;
        top = top.next; 
        return deletedData;
    }

    
    public LoanOperation peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}