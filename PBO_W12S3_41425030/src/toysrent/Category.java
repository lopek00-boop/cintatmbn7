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
public class Category { // Mendeklarasikan kelas publik bernama Category untuk data kategori mainan

    private String categoryId; // Menyimpan ID unik kategori secara private
    private String categoryName; // Menyimpan nama kategori secara private
    private String description; // Menyimpan deskripsi kategori secara private

    public Category(String categoryId, String categoryName, // Constructor untuk menginisialisasi objek Category
                    String description) {
        this.categoryId = categoryId; // Mengisi atribut categoryId milik objek dengan nilai parameter
        this.categoryName = categoryName; // Mengisi atribut categoryName milik objek dengan nilai parameter
        this.description = description; // Mengisi atribut description milik objek dengan nilai parameter
    }

    public String getCategoryId() { // Getter untuk mengambil nilai categoryId
        return categoryId; // Mengembalikan nilai atribut categoryId
    }

    public String getCategoryName() { // Getter untuk mengambil nilai categoryName
        return categoryName; // Mengembalikan nilai atribut categoryName
    }

    public String getDescription() { // Getter untuk mengambil nilai description
        return description; // Mengembalikan nilai atribut description
    }

    @Override // Menandakan method ini menimpa method bawaan kelas Object
    public String toString() { // Mengubah objek Category menjadi format String yang mudah dibaca
        return categoryName + " - " + description; // Menggabungkan nama kategori dan deskripsi menjadi satu baris teks
    }
}
