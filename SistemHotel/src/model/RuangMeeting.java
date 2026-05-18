/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class RuangMeeting extends ItemHotel {
    private int kapasitas;
    private String fasilitas;

    public RuangMeeting (int id, String namaItem, int hargaPerMalam, int kapasitas, String fasilitas){
        super(id, namaItem, hargaPerMalam);
        this.kapasitas = kapasitas;
        this.fasilitas = fasilitas;
    }

    @Override
    public void booking() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void batalBooking() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
