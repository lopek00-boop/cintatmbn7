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
public class OrderLine { // Mendeklarasikan kelas publik OrderLine untuk menyimpan rincian item pada pesanan

    private Item item; // Menyimpan objek Item yang disewa secara private
    private int quantity; // Menyimpan jumlah unit barang yang disewa secara private
    private int rentalDays; // Menyimpan lama hari penyewaan secara private

    public OrderLine(Item item, int quantity, int rentalDays) { // Constructor untuk menginisialisasi objek OrderLine
        if (item == null || quantity <= 0 || rentalDays <= 0) { // Memvalidasi agar item tidak null serta jumlah dan hari sewa lebih dari 0
            throw new IllegalArgumentException("Invalid order line."); // Melempar exception jika input tidak valid
        }

        this.item = item; // Mengisi atribut item milik objek dengan nilai parameter
        this.quantity = quantity; // Mengisi atribut quantity milik objek dengan nilai parameter
        this.rentalDays = rentalDays; // Mengisi atribut rentalDays milik objek dengan nilai parameter
    }

    public Item getItem() { // Getter untuk mengambil objek Item
        return item; // Mengembalikan nilai atribut item
    }

    public int getQuantity() { // Getter untuk mengambil jumlah unit yang disewa
        return quantity; // Mengembalikan nilai atribut quantity
    }

    public int getRentalDays() { // Getter untuk mengambil durasi sewa dalam hari
        return rentalDays; // Mengembalikan nilai atribut rentalDays
    }

    public double calculateSubtotal() { // Method untuk menghitung total harga baris pesanan ini
        return item.calculateRentalPrice(rentalDays) * quantity; // Mengalikan harga sewa per hari item dengan jumlah unit
    }
}
