/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;

/**
 *
 * @author ASUS
 */
// Nama : Cinta Tambunan 
// NIM  : 41425030
public enum OrderStatus { // Mendeklarasikan tipe enum OrderStatus untuk daftar status pesanan sewa
    PENDING, // Konstanta status pesanan yang masih menunggu konfirmasi/proses
    CONFIRMED, // Konstanta status pesanan yang telah dikonfirmasi
    SHIPPED, // Konstanta status pesanan yang sedang dikirim
    COMPLETED, // Konstanta status pesanan yang telah selesai
    CANCELLED // Konstanta status pesanan yang dibatalkan
}
