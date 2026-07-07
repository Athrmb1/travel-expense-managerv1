/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.DatabaseConnection;
import model.Trip;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class TripDAO {
      public int saveTrip(Trip trip) throws SQLException{
        Connection con = DatabaseConnection.getConnection();
        String sql="insert into trips(trip_name,destination,total_budget,start_date,end_date)values(?,?,?,?,?)";
        PreparedStatement preparedStatement=con.prepareStatement(sql,new String[]{"TRIP_ID"});
        preparedStatement.setString(1, trip.getTripName());
        preparedStatement.setString(2, trip.getDestination());
        preparedStatement.setDouble(3, trip.getTotalBudget());
        preparedStatement.setDate(4, java.sql.Date.valueOf(trip.getStartDate()));
        preparedStatement.setDate(5, java.sql.Date.valueOf(trip.getEndDate()));
         preparedStatement.executeUpdate();
        ResultSet rs=preparedStatement.getGeneratedKeys();
        System.out.println("Trip saved successfully!");
        if(rs.next()){
           return rs.getInt(1);  
        }
        rs.close();
        preparedStatement.close();
        con.close();
        throw new SQLException("Failed to retrive generated trip ID.");
        
        
        
    }
     public ArrayList<Trip>getAllTrips()throws SQLException{
         ArrayList<Trip>trips=new ArrayList<>();
         Connection con=DatabaseConnection.getConnection();
         String Sql="SELECT * FROM trips";
         PreparedStatement preparedStatement=con.prepareStatement(Sql);
         ResultSet resultset=preparedStatement.executeQuery();
         while(resultset.next()){
             String name=resultset.getString("trip_name");
             String destination=resultset.getString("destination");
             double totelBudget=resultset.getDouble("total_budget");
             LocalDate startDate=resultset.getDate("start_date").toLocalDate();
             LocalDate endDate=resultset.getDate("end_date").toLocalDate();
             Trip trip= new Trip(name,destination,totelBudget,startDate,endDate);
             trips.add(trip);
         }
        resultset.close();
        preparedStatement.close();
        con.close();
        return trips;
     }
}
