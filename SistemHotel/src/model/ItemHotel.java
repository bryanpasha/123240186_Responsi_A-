/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public abstract class ItemHotel {
  protected int id; 
  protected String  namaItem;  
  protected int hargaPerMalam;
  
  public ItemHotel (int id, String namaItem, int hargaPerMalam){
      this.id = id;
      this.namaItem = namaItem;
      this.hargaPerMalam = hargaPerMalam;
  }

    public int getId() {
        return id;
    }

    public String getNamaItem() {
        return namaItem;
    }

    public int getHargaPerMalam() {
        return hargaPerMalam;
    }
  
  public abstract void booking();
  public abstract void batalBooking();
    
}
