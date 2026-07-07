/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import database.DatabaseConnection;
import model.Expense;
import model.Category;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.time.LocalDate;

public class ExpenseDAO {
    public void saveExpense(Expense expense) throws SQLException{
        Connection con=DatabaseConnection.getConnection();
        String sql="INSERT INTO expenses(amount,description,category,expense_date,trip_id)values(?,?,?,?,?)";
        PreparedStatement preparedStatement=con.prepareStatement(sql);
        preparedStatement.setDouble(1, expense.getAmount());
        preparedStatement.setString(2, expense.getDescription());
        preparedStatement.setString(3, expense.getCategory().name());
        preparedStatement.setDate(4, java.sql.Date.valueOf(expense.getDate()));
        preparedStatement.setInt(5, expense.getTripID());
        preparedStatement.executeUpdate();
        System.out.println("Expense saved successfully!");
        preparedStatement.close();
        con.close();
       
    }
     public ArrayList<Expense>getAllExpenses()throws SQLException{
        ArrayList<Expense>expenses=new ArrayList<>();
        Connection con=DatabaseConnection.getConnection();
        String Sql="SELECT * FROM expenses";
        PreparedStatement preparedStatement=con.prepareStatement(Sql);
        ResultSet resultset=preparedStatement.executeQuery();
        while(resultset.next()){
            double amount=resultset.getDouble("amount");
            String description=resultset.getString("description");
            Category category=Category.valueOf(resultset.getString("category"));
            LocalDate date=resultset.getDate("expense_date").toLocalDate();
            int tripId=resultset.getInt("trip_id");
            Expense expense = new Expense(amount,description,category,date,tripId);
            expenses.add(expense);
        }
        resultset.close();
        preparedStatement.close();
        con.close();
        return expenses;
        }
        
}
