/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;
import util.DatabaseConnection;

/**
 *
 * @author Lab Informatika
 */
public class UserDAO {
    private Connection conn;
    
    public UserDAO(){
        this.conn = DatabaseConnection.getConnection();
    }
    
    public boolean registerUser(String username, String password){
        String sql = "INSERT INTO users (username,password) VALUES (?,?)";
        try (PreparedStatement pstmt = conn.prepareStatement (sql)){
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Register Gagal: " + e.getMessage());
            return false;
        }
    }
    
    public boolean loginUser(String username, String password){
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = conn.prepareStatement (sql)){
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Login Gagal: " + e.getMessage());
            return false;
        }
    } 
    
    
}
