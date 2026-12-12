package com.library.model;
//Reminder: Commit here pud
//These are just interfaces for the model classes
// any that leaves the shelf
public interface Borrowable {
    void borrow(String borrowerName);
    void returnItem(); // return item ra da shelf
    boolean isBorrowed();
    String getBorrowerName();
}