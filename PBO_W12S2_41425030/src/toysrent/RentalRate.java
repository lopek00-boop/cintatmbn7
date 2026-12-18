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
public class RentalRate { // Mendeklarasikan kelas publik RentalRate untuk mengatur tarif sewa dan batas hari minimum

    private double pricePerDay; // Menyimpan tarif sewa per hari secara private
    private int minimumDays; // Menyimpan batas minimal hari penyewaan secara private

    public RentalRate(double pricePerDay, int minimumDays) { // Constructor untuk menginisialisasi objek RentalRate
        this.pricePerDay = pricePerDay; // Mengisi atribut pricePerDay milik objek dengan nilai parameter
        this.minimumDays = minimumDays; // Mengisi atribut minimumDays milik objek dengan nilai parameter
    }

    public double getPricePerDay() { // Getter untuk mengambil nilai tarif per hari
        return pricePerDay; // Mengembalikan nilai atribut pricePerDay
    }

    public int getMinimumDays() { // Getter untuk mengambil batas hari minimum penyewaan
        return minimumDays; // Mengembalikan nilai atribut minimumDays
    }

    public double calculateCost(int days) { // Method untuk menghitung biaya sewa berdasarkan jumlah hari
        if (days < minimumDays) { // Mengecek apakah jumlah hari sewa lebih kecil dari batas hari minimum
            days = minimumDays; // Menyesuaikan jumlah hari menjadi minimumDays jika kurang dari batas minimum
        }

        return pricePerDay * days; // Mengalikan tarif per hari dengan jumlah hari yang berlaku
    }
}
