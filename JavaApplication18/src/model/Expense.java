/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Category;
import java.time.LocalDate;

public class Expense {
    private double amount;
    private String description;
    private Category category;
    private LocalDate date;
    private int tripID;

    public int getTripID() {
        return tripID;
    }

    public Expense(double amount, String description, Category category, LocalDate date,int tripID) {
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.date = date;
        this.tripID=tripID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
    
}
