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
public abstract class Item { // Mendeklarasikan kelas abstrak Item sebagai kelas induk barang/mainan (tidak bisa diinstansiasi langsung)

    private String itemId; // Menyimpan ID unik barang secara private
    private String itemName; // Menyimpan nama barang/mainan secara private
    private Category category; // Menyimpan objek Category sebagai kategori barang
    private int stock; // Menyimpan jumlah stok barang yang tersedia
    private RentalRate rentalRate; // Menyimpan objek RentalRate untuk aturan tarif sewa

    public Item(String itemId, String itemName, // Constructor untuk menginisialisasi atribut dasar Item
                Category category, int stock,
                RentalRate rentalRate) {

        this.itemId = itemId; // Mengisi atribut itemId milik objek dengan nilai parameter
        this.itemName = itemName; // Mengisi atribut itemName milik objek dengan nilai parameter
        this.category = category; // Mengisi atribut category milik objek dengan nilai parameter
        this.stock = stock; // Mengisi atribut stock milik objek dengan nilai parameter
        this.rentalRate = rentalRate; // Mengisi atribut rentalRate milik objek dengan nilai parameter
    }

    public String getItemId() { // Getter untuk mengambil nilai itemId
        return itemId; // Mengembalikan nilai atribut itemId
    }

    public String getItemName() { // Getter untuk mengambil nilai itemName
        return itemName; // Mengembalikan nilai atribut itemName
    }

    public Category getCategory() { // Getter untuk mengambil objek Category
        return category; // Mengembalikan nilai atribut category
    }

    public int getStock() { // Getter untuk mengambil jumlah stok saat ini
        return stock; // Mengembalikan nilai atribut stock
    }

    public RentalRate getRentalRate() { // Getter untuk mengambil objek RentalRate
        return rentalRate; // Mengembalikan nilai atribut rentalRate
    }

    public boolean rentItem(int quantity) throws RentalException { // Method untuk memproses penyewaan barang sebanyak quantity
        // Memastikan jumlah penyewaan lebih dari nol 
        if (quantity <= 0){ 
            throw new RentalException( 
            "Quantity penyewaan harus lebih dari 0."
            );
        }
        //Memeriksa apakah stok mencukupi 
        if (quantity > stock) {
            throw new RentalException(
            "Stock tidak mencukupi. Stok tersedia: " + stock
            );
        }
        // Mengurangi stok jika proses penyewaan valid 
        stock -= quantity;
        
        return true;
    }

    public void returnItem(int quantity) { // Method untuk mengembalikan stok barang setelah masa sewa selesai
        if (quantity > 0) { // Memastikan jumlah pengembalian bernilai positif
            stock += quantity; // Menambahkan kembali jumlah barang ke stok tersedia
        }
    }

    public abstract double calculateRentalPrice(int days); // Method abstrak yang wajib diimplementasikan subclass sesuai rumus harga sewanya

    public void displayItem() { // Method untuk menampilkan informasi dasar barang ke konsol
        System.out.println("Item ID  : " + itemId); // Mencetak ID barang
        System.out.println("Name     : " + itemName); // Mencetak nama barang
        System.out.println("Category : " + category); // Mencetak kategori barang (memanggil toString() dari Category)
        System.out.println("Stock    : " + stock); // Mencetak sisa stok barang
    }
}
