package com.example;

public class  Book {
    private String title; 
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean avalilable;
    private int timesLoaned;
    private CustomStack loanHistory;
    private String borrowerName;
    private String date;

    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;   
        this.author = author;
        this.publicationYear = publicationYear;
        this.avalilable = true;
        this.timesLoaned = 0;
        this.loanHistory = new CustomStack();

    }
    public void showLastLoanInfo() {
        LoanOperation lastOp = loanHistory.peek();
        if (lastOp != null) {
            System.out.println("Último movimiento: " + lastOp.toString());
        } else {
            System.out.println("Este libro no tiene historial reciente.");
        }
    }
    public void lend() {
        if(this.avalilable) {
            this.avalilable = false;
            this.timesLoaned++;
           LoanOperation op = new LoanOperation(borrowerName, date);
            loanHistory.push(op);
            System.out.println("Éxito: Has tomado prestado '" + this.title + "'.");
        } else {
            System.out.println("Error: El libro '" + this.title + "' ya está prestado.");
        }
    }
    public void returnBook() {
        if(!this.avalilable) {
            this.avalilable = true;
            System.out.println("Éxito: Has devuelto '" + this.title + "'.");
        } else {
            System.out.println("Error: El libro '" + this.title + "' no estaba prestado.");
        }
    }


    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return isAvailable(); }
    public int getTimesLoaned() { return timesLoaned; }

    public void steTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Error: El título no puede estar vacío.");
        }
    }
    public void setIsbn(String isbn) {
        if (isbn != null && !isbn.isEmpty()) {
            this.isbn = isbn;
        } else {
            System.out.println("Error: El ISBN no puede estar vacío.");
        }
    }
    public void setAuthor(String author) {
      this.author = author;
       
    }
    public void setPublicationYear(int publicationYear) {
        if (publicationYear > 0) {
            this.publicationYear = publicationYear;
        } else {
            System.out.println("Error: El año de publicación debe ser positivo.");
        }
    }
    public void setTimesLoaned(int timesLoaned) {
        if (timesLoaned >= 0) {
            this.timesLoaned = timesLoaned;
        } else {
            System.out.println("Error: El número de veces prestado no puede ser negativo.");
        }
    }
    public void setAvailable(boolean available) {
        this.avalilable = available;
    }
    public void undoLastLoan() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'undoLastLoan'");
    }
}