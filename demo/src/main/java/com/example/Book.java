package com.example;

public class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available; // Corregido el nombre (estaba avalilable)
    private int timesLoaned;
    private CustomStack loanHistory;

    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
        this.loanHistory = new CustomStack();
    }

    // --- LÓGICA DE PRÉSTAMO CORREGIDA ---
    
    // Ahora recibe nombre y fecha
    public void lend(String borrowerName, String date) {
        if (this.available) {
            this.available = false;
            this.timesLoaned++;
            
            // Creamos el registro con los datos que recibimos
            LoanOperation op = new LoanOperation(borrowerName, date);
            loanHistory.push(op);
            
            System.out.println("Éxito: Has tomado prestado '" + this.title + "'.");
        } else {
            System.out.println("Error: El libro '" + this.title + "' ya está prestado.");
        }
    }

    public void returnBook() {
        if (!this.available) {
            this.available = true;
            System.out.println("Éxito: Has devuelto '" + this.title + "'.");
        } else {
            System.out.println("Error: El libro '" + this.title + "' no estaba prestado.");
        }
    }

    // --- MÉTODO UNDO IMPLEMENTADO ---
    public void undoLastLoan() {
        if (!loanHistory.isEmpty()) {
            LoanOperation lastOp = loanHistory.pop(); // Sacamos el último registro de la pila
            this.available = true; // El libro vuelve a estar disponible
            
            // Opcional: bajar el contador si se considera un error
            if (this.timesLoaned > 0) this.timesLoaned--;
            
            System.out.println("Deshacer completado. Se eliminó el registro: " + lastOp.toString());
        } else {
            System.out.println("No hay préstamos para deshacer.");
        }
    }

    public void showLastLoanInfo() {
        LoanOperation lastOp = loanHistory.peek();
        if (lastOp != null) {
            System.out.println("Último movimiento: " + lastOp.toString());
        } else {
            System.out.println("Este libro no tiene historial reciente.");
        }
    }

    // --- Getters y Setters ---
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return available; }
    public int getTimesLoaned() { return timesLoaned; }

    // Validaciones simples
    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) this.title = title;
    }
    public void setIsbn(String isbn) {
        if (isbn != null && !isbn.isEmpty()) this.isbn = isbn;
    }
    public void setAuthor(String author) { this.author = author; }
    public void setPublicationYear(int year) { if (year > 0) this.publicationYear = year; }
    public void setTimesLoaned(int times) { if (times >= 0) this.timesLoaned = times; }
    public void setAvailable(boolean available) { this.available = available; }
}