/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication18;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author athrn
 */
public class Trip {
  private String tripName;  
  private String destination;
  private double totalBudget;
  private LocalDate startDate;
  private LocalDate endDate;
  private ArrayList<Expense> expenses;

    public Trip(String tripName, String destination,double totalBudget,LocalDate startDate,LocalDate endDate) {
        this.tripName = tripName;
        this.destination = destination;
        this.totalBudget = totalBudget;
        this.startDate = startDate;
        this.endDate = endDate;
         expenses = new ArrayList<>();
    }

    public String getTripName() {
        return tripName;
    }

    public void setTripName(String tripName) {
        this.tripName = tripName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(double totalBudget) {
        this.totalBudget = totalBudget;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public void addExpense(Expense expense){
        expenses.add(expense);
    }
  
}
