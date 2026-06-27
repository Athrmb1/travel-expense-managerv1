/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication18;

import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author athrn
 */
public class BudgetCalculator {
      private ArrayList<Expense> expenses;
      private double totalBudget;

    public BudgetCalculator(ArrayList<Expense> expenses, double totalBudget) {
        this.totalBudget = totalBudget;
        this.expenses= expenses;
    }

    public double calculatorTotalSpent(){
       double Total=0;
      for(Expense e:expenses){
        Total +=e.getAmount();
      }return Total;
    }
    public double calculateRemainingBudget(){
        double Remain=totalBudget-calculatorTotalSpent();
        return Remain;
    }
  
    
    public int calculateDaysLeft(LocalDate startDate,LocalDate endDate){
        return (int) ChronoUnit.DAYS.between(startDate, endDate);
        
    }
     public double calculateDailyBudget(LocalDate startDate,LocalDate endDate){
     double Remain=calculateRemainingBudget();
     int DaysLeft=calculateDaysLeft( startDate, endDate);
     if(DaysLeft <= 0){
         return 0;
     }return Remain/DaysLeft;
    }
}
