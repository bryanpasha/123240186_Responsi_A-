/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Lab Informatika
 */
public class DatabaseConnection {
    private static  final  String URL = "jdbc:mysql://localhost:3306/manajemen_hotel";
    private static  final  String USER = "root";
    private static  final  String PASS = "";
    
    private static  Connection connection;
    public static  Connection getConnection(){
        if (connection == null){
            try {
                connection = DriverManager.getConnection(URL,USER,PASS);
                System.err.println("Koneksi DB berhasil!");
            } catch (SQLException e) {
                System.out.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return connection;
    }
}
