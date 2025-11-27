package com.example;

public class LoanOperation {
    private String borrowerName;
    private String date;

    public LoanOperation(String borrowerName, String date) {
        this.borrowerName = borrowerName;
        this.date = date;
    }
    public String toString() {
        return "Prestado a: " + borrowerName + " (" + date + ")";
    }
}

