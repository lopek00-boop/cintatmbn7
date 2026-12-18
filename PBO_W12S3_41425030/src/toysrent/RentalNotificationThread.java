/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;

/**
 *
 * @author ASUS
 */
public class RentalNotificationThread extends Thread {

    private String message;

    // Constructor untuk menerima pesan notifikasi
    public RentalNotificationThread(String message) {
        this.message = message;
    }

    // Method yang dijalankan ketika thread dimulai
    @Override
    public void run() {

        System.out.println(
                Thread.currentThread().getName()
                + " : " + message
        );

    }
}
