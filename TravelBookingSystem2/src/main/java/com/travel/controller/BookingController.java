package com.travel.controller;

import com.travel.model.Booking;
import com.travel.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingController {
    public List<Booking> getRecentBookings() throws SQLException {
    List<Booking> list = new ArrayList<>();
    
   
    String query = "SELECT booking_id, customer_name, destination, ticket_price, travel_date, status FROM booking ORDER BY booking_id DESC LIMIT 5";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query);
         ResultSet rs = pstmt.executeQuery()) {
        
        while (rs.next()) {
           
            list.add(new Booking(
                rs.getInt("booking_id"),
                rs.getString("customer_name"),
                rs.getString("destination"),
                rs.getDouble("ticket_price"),
                rs.getString("travel_date"),
                rs.getString("status") 
            ));
        }
    }
    return list;
}
    
    
public int getTotalBookings() throws SQLException {
    String query = "SELECT COUNT(*) FROM booking";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query);
         ResultSet rs = pstmt.executeQuery()) {
        
        if (rs.next()) {
            return rs.getInt(1); 
        }
    }
    return 0; 
}

public int getPendingCount() throws SQLException {
    
    String query = "SELECT COUNT(*) FROM booking WHERE Status = 'Pending'";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query);
         ResultSet rs = pstmt.executeQuery()) {
        
        if (rs.next()) {
            return rs.getInt(1);
        }
    }
    return 0;
}

public int getCompletedCount() throws SQLException {
    
    String query = "SELECT COUNT(*) FROM booking WHERE status = 'Completed'";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query);
         ResultSet rs = pstmt.executeQuery()) {
        
        if (rs.next()) {
            return rs.getInt(1);
        }
    }
    return 0;
}
}















