/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemhotel;
import util.DatabaseConnection;
import view.LoginFrame;

/**
 *
 * @author Lab Informatika
 */
public class SistemHotel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DatabaseConnection.getConnection();
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run(){
            new LoginFrame().setVisible(true);
        }
    });
    }
}
