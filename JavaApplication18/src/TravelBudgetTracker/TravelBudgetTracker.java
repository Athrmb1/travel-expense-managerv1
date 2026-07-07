/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TravelBudgetTracker;

import service.BudgetCalculator;
import dao.TripDAO;
import dao.ExpenseDAO;
import model.Expense;
import model.Category;
import model.Trip;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
public class TravelBudgetTracker {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
        // TODO code application logic here
        printLine();
        System.out.println("         TRAVEL BUDGET TRACKER      ");
        printLine();
        System.out.println("==========CREATE NEW TRIP ==========");
        Scanner input = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();
        TripDAO tripDAO = new TripDAO();
        ExpenseDAO expenseDAO = new ExpenseDAO();
        System.out.print("Enter Trip Name: ");
        String tripName = input.nextLine();
        System.out.print("Enter Destination: ");
        String destination = input.nextLine();
        System.out.print("Enter Budget: ");
        double budget = input.nextDouble();
        System.out.print("Enter Start Date(yyyy-MM-dd): ");
        LocalDate startdate = LocalDate.parse(input.next());
        System.out.print("Enter end Date(yyyy-MM-dd): ");
        LocalDate enddate = LocalDate.parse(input.next());
        Trip trip = new Trip(tripName, destination, budget, startdate, enddate);
        int tripId = tripDAO.saveTrip(trip);
        System.out.println("Trip ID:" + tripId);
        System.out.println("========== EXPENSES ==========");
        System.out.print("How many expenses do you want to add?: ");
        int numExpense = input.nextInt();
        for (int i = 0; i < numExpense; i++) {
            System.out.println("----------------" + "Expense " + (i + 1) + "----------------");
            System.out.print(" Amount: ");
            double amount = input.nextDouble();
            input.nextLine();
            System.out.print("Description: ");
            String description = input.nextLine();
            System.out.print("Choose category: ");
            System.out.println(" Choose Category:\n"
                    + "\n"
                    + "- FOOD\n"
                    + "- TRANSPORTATION\n"
                    + "- HOTEL\n"
                    + "- SHOPPING\n"
                    + "- ENTERTAINMENT\n"
                    + "- OTHER");
            String categoryInput = input.next();
            Category category = Category.valueOf(categoryInput.toUpperCase());

            System.out.print("Enter Date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(input.next());

            Expense expense = new Expense(amount, description, category, date, tripId);
            expenses.add(expense);
            expenseDAO.saveExpense(expense);
        }
        printLine();
        System.out.println("         TRIP SUMMARY                ");
        printLine();
        BudgetCalculator bc = new BudgetCalculator(expenses, budget);
        System.out.println("Total Spent:" + bc.calculatorTotalSpent());
        System.out.println("Remaining Budget: " + bc.calculateRemainingBudget());
        System.out.println("Days Left: " + bc.calculateDaysLeft(trip.getStartDate(), trip.getEndDate()));
        System.out.println("Daily Budget: " + bc.calculateDailyBudget(trip.getStartDate(), trip.getEndDate()));
        printLine();
        System.out.println("Thank you for using Travel Budget Tracker!");
        printLine();
        input.close();
    }

    private static void printLine() {
        System.out.println("====================================");
    }
}
