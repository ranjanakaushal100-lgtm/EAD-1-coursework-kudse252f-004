package com.travel.controller;

import com.travel.model.User;
import com.travel.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class userController {
    
    public void addUser(User user) throws SQLException {
       
        String query = "INSERT INTO system_user (name, mobile, username, password, role) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getMobile());
            pstmt.setString(3, user.getUsername());
            pstmt.setString(4, user.getPassword());
            pstmt.setString(5, user.getRole());
            
            pstmt.executeUpdate();
        }
    }

    
    public boolean loginUser(String username, String password) {
        String query = "SELECT * FROM system_user WHERE username = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next(); 
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<User> getAllUsers() throws SQLException {
        List<User> userList = new ArrayList<>();
        String query = "SELECT * FROM system_user";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                userList.add(new User(rs.getInt("id"), rs.getString("name"), rs.getString("mobile"), 
                                      rs.getString("username"), rs.getString("password"), rs.getString("role")));
            }
        }
        return userList;
    }

    
    public void deleteUser(int id) throws SQLException {
        String query = "DELETE FROM system_user WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    public boolean updatePassword(int userId, String oldPassword, String newPassword) {
    String query = "UPDATE system_user SET password = ? WHERE id = ? AND password = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query)) {
        pstmt.setString(1, newPassword);
        pstmt.setInt(2, userId);
        pstmt.setString(3, oldPassword);
        return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}