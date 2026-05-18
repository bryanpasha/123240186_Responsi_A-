/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.UserDAO;
import view.LoginFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */
public class AuthController {
    private UserDAO userDAO;
    private LoginFrame loginView;
    
    public AuthController (LoginFrame loginView){
        this.loginView = loginView;
        this.userDAO = new UserDAO();
    }
    
    public AuthController (){
        this.userDAO = new model.UserDAO();
    }
    
    public void prosesLogin (String username, String password){
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
          JOptionPane.showMessageDialog(loginView, "Username / Password ga boleh kosong!!!", "Peringatan", 
            JOptionPane.WARNING_MESSAGE);
            return;
        } 
        
        boolean isValid = userDAO.loginUser(username, password);
        if (isValid){
            JOptionPane.showMessageDialog(loginView, "Login berhasil " + username);
            loginView.dispose();
            new view.MainFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(loginView, "Username / Password Salah!!!", "Login gagal", 
            JOptionPane.ERROR_MESSAGE);
        }
        
    }
    
     public void prosesRegister (String username, String password, String confirmPassowrd, javax.swing.JFrame frame){
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
          JOptionPane.showMessageDialog(frame, "Username / Password ga boleh kosong!!!", "Peringatan", 
            JOptionPane.WARNING_MESSAGE);
            return;
        } 
        
        if(!password.equals(confirmPassowrd)){
             JOptionPane.showMessageDialog(frame, "Password dan konfirmasi password tidak cocok!!!", "Peringatan", 
            JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        boolean isSuccess = userDAO.registerUser(username, password);
        if (isSuccess){
            JOptionPane.showMessageDialog(loginView, "Login berhasil " + username);
            loginView.dispose();
            new view.MainFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(loginView, "Username / Password Salah!!!", "Login gagal", 
            JOptionPane.ERROR_MESSAGE);
        }
        
    }
    
    
    
}
