/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;

/**
 *
 * @author ASUS
 */
public class RentalException extends Exception{
    // Cunstroctor untuk menyimpan pesan kesalahan 
    public RentalException(String message) { 
        super(message);
    }
}
