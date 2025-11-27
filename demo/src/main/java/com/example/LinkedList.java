package com.example;

public class LinkedList<T> {
    
    private Node<T> head; 
    private int size;     

    
    private static class Node<T> {
        T data;         
        Node<T> next;   

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

   
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    
    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            head = newNode;
        } else {
            Node<T> current = head;

            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode; 
        }
        size++; 
    }

  
    public T get(int index) {
        if (index < 0 || index >= size) {
            return null; 
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

   
    public void remove(T data) {
        if (isEmpty()) return;


        if (head.data.equals(data)) {
            head = head.next;
            size--;
            return;
        }

        Node<T> current = head;
        Node<T> previous = null;

        while (current != null && !current.data.equals(data)) {
            previous = current;
            current = current.next;
        }

        
        if (current != null) {
            previous.next = current.next; 
            size--;
        }
    }


    public void clear() {
        
        head = null;
        size = 0;
    }

    
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true; 
            }
            current = current.next;
        }
        return false; 
    }

    
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
    
    
    public void printList() {
        Node<T> current = head;
        System.out.print("[ ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println("]");
    }
}