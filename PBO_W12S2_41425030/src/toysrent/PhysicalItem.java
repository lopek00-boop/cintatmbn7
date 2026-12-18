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
public class PhysicalItem extends Item { // Mendeklarasikan kelas PhysicalItem sebagai turunan (subclass) dari kelas abstrak Item

    public PhysicalItem(String itemId, String itemName, // Constructor untuk menginisialisasi objek PhysicalItem
                        Category category, int stock,
                        RentalRate rentalRate) {

        super(itemId, itemName, category, stock, rentalRate); // Memanggil constructor kelas induk (Item) untuk mengisi atribut dasar mainan
    }

    @Override // Menandakan method ini mengimplementasikan method abstrak calculateRentalPrice() dari Item
    public double calculateRentalPrice(int days) { // Menghitung biaya sewa mainan fisik berdasarkan jumlah hari
        return getRentalRate().calculateCost(days); // Memanggil calculateCost(days) dari objek RentalRate untuk menghitung total tarif
    }

    @Override // Menandakan method ini menimpa (override) method displayItem() dari kelas induk Item
    public void displayItem() { // Menampilkan informasi lengkap mainan fisik ke konsol
        super.displayItem(); // Memanggil displayItem() milik Item untuk mencetak ID, nama, kategori, dan stok
        System.out.println("Type     : Physical Toy"); // Mencetak jenis mainan sebagai mainan fisik
        System.out.println("Price/Day: Rp " // Mencetak label harga sewa per hari dalam Rupiah
                + getRentalRate().getPricePerDay()); // Mengambil dan menampilkan nominal tarif per hari dari RentalRate
    }
}