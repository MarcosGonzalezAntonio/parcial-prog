package com.example;

public class Librery {
    private Node head;
    
    // Clase interna Node
    private class Node {
        Book book;
        Node next;
        public Node(Book book) {
            this.book = book;
            this.next = null;
        }
    }

    // --- CONSTRUCTOR CORREGIDO ---
    // Antes tenías "public void Libreary", eso estaba mal.
    public Librery() {
        this.head = null;
    }

    // --- GESTIÓN ---
    public void addBook(Book book) {
        Node newNode = new Node(book);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void removeBook(String isbn) {
        if (head == null) return;

        if (head.book.getIsbn().equals(isbn)) {
            head = head.next;
            return;
        }

        Node current = head;
        Node previous = null;

        while (current != null && !current.book.getIsbn().equals(isbn)) {
            previous = current;
            current = current.next;
        }

        if (current != null) {
            previous.next = current.next;
        }
    }

    // --- CONSULTAS ---
    public void getLoanedBooks() {
        System.out.println("\n--- Libros Prestados ---");
        Node current = head;
        boolean found = false;
        
        while (current != null) {
            if (!current.book.isAvailable()) {
                System.out.println("- " + current.book.getTitle() + 
                                   " (Veces prestado: " + current.book.getTimesLoaned() + ")");
                found = true;
            }
            current = current.next;
        }
        
        if (!found) {
            System.out.println("  (No hay libros prestados actualmente)");
        }
    }

    public void getAvailableBooks() {
        System.out.println("\n--- Libros Disponibles ---");
        Node current = head;
        while (current != null) {
            if (current.book.isAvailable()) {
                System.out.println("- " + current.book.getTitle());
            }
            current = current.next;
        }
    }

    // --- BÚSQUEDAS ---
    public Book[] findBooksByTitle(String text) {
        int count = 0;
        Node current = head;
        while (current != null) {
            if (current.book.getTitle().toLowerCase().contains(text.toLowerCase())) {
                count++;
            }
            current = current.next;
        }
        
        Book[] result = new Book[count];
        int index = 0;
        current = head;
        while (current != null) {
            if (current.book.getTitle().toLowerCase().contains(text.toLowerCase())) {
                result[index++] = current.book;
            }
            current = current.next;
        }
        return result;
    }

    public Book[] findBooksByAuthor(String authorName) {
        int count = 0;
        Node current = head;
        while (current != null) {
            if (current.book.getAuthor().toLowerCase().contains(authorName.toLowerCase())) {
                count++;
            }
            current = current.next;
        }

        Book[] results = new Book[count];
        current = head;
        int index = 0;
        while (current != null) {
            if (current.book.getAuthor().toLowerCase().contains(authorName.toLowerCase())) {
                results[index] = current.book;
                index++;
            }
            current = current.next;
        }
        return results;
    }

    public Book findBookByIsbn(String isbn) {
        Node current = head;
        while (current != null) {
            if (current.book.getIsbn().equals(isbn)) {
                return current.book;
            }
            current = current.next;
        }
        return null;
    }

    public void getStatistics() {
        int total = 0;
        int available = 0;
        int loaned = 0;

        Node current = head;
        while (current != null) {
            total++;
            if (current.book.isAvailable()) {
                available++;
            } else {
                loaned++;
            }
            current = current.next;
        }
        System.out.println("\nEstadísticas: Total=" + total + " | Disp=" + available + " | Prestados=" + loaned);
    }
}