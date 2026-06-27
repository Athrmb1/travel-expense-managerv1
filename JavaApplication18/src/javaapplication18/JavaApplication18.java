/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication18;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author athrn
 */
public class JavaApplication18 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Welcome to Travel Budget Tracker");
        
        ArrayList<Expense> expenses= new ArrayList<>();
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Trip Name: ");
        String tripName=input.nextLine();
        System.out.print("Enter Destination: ");
        String destination=input.nextLine();
        System.out.print("Enter Budget: ");
        double budget=input.nextDouble();
        System.out.print("Enter Start Date: ");
        LocalDate startdate=LocalDate.parse(input.next());
        System.out.print("Enter end Date: ");
        LocalDate enddate=LocalDate.parse(input.next());
        Trip trip=new Trip(tripName,destination,budget,startdate,enddate);
        
        System.out.print("Enter number of expenses: ");
        int Numexpense=input.nextInt();
       for(int i=0;i<Numexpense;i++){
            System.out.println(" Expense "+i+1);
            System.out.print(" Amount: ");
            double amount=input.nextDouble();
            System.out.print("Description: ");
            String description=input.nextLine();
            System.out.print("Choose category: ");
           System.out.println(" FOOD,\n"
                   + "    TRANSPORTATION,\n"
                   + "    HOTEL,\n"
                   + "    SHOPPING,\n"
                   + "    ENTERTAINMENT,\n"
                   + "    OTHER");
            String categoryInput=input.next();
            Category category=Category.valueOf(categoryInput.toUpperCase());
            
            System.out.print("Enter Date (yyyy-MM-dd): ");
            LocalDate date=LocalDate.parse(input.next());
            
            Expense expense=new Expense(amount,description,category,date);
            expenses.add(expense);
       }
     
        BudgetCalculator bc=new BudgetCalculator(expenses,budget);
        System.out.println("Total Spent:"+bc.calculatorTotalSpent());
        System.out.println("Remaining Budget: "+bc.calculateRemainingBudget());
        System.out.println("Days Left: "+bc.calculateDaysLeft(LocalDate.MAX, LocalDate.MAX));
        System.out.println("Daily Budget: "+bc.calculateDailyBudget(LocalDate.MAX, LocalDate.MAX));
        
    }
    
}
