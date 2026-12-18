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
public class Admin extends User { // Mendeklarasikan kelas Admin sebagai turunan (subclass) dari kelas User

    public Admin(String userId, String name, // Constructor untuk menginisialisasi objek Admin
                 String email, String phone,
                 Address address) {

        super(userId, name, email, phone, address); // Memanggil constructor kelas induk (User) untuk mengisi atribut bawaan
    }

    public void manageItems() { // Method khusus Admin untuk mengelola data barang/mainan
        System.out.println("Admin is managing toy items."); // Mencetak pesan aktivitas pengelolaan mainan ke konsol
    }

    public void manageOrders() { // Method khusus Admin untuk mengelola pesanan penyewaan
        System.out.println("Admin is managing rental orders."); // Mencetak pesan aktivitas pengelolaan pesanan ke konsol
    }

    @Override // Menandakan method ini menimpa (override) method displayInfo() dari kelas User
    public void displayInfo() { // Method untuk menampilkan informasi lengkap Admin
        super.displayInfo(); // Memanggil method displayInfo() milik kelas induk (User) untuk mencetak data dasar
        System.out.println("Role    : Administrator"); // Menambahkan informasi peran khusus sebagai Administrator
    }
}
