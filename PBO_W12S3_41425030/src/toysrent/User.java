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
public class User { // Mendeklarasikan kelas induk User untuk data dasar pengguna sistem
    // ID unik pengguna
    private String userId; // Menyimpan ID unik pengguna secara private
    private String name; // Menyimpan nama lengkap pengguna secara private
    private String email; // Menyimpan alamat email pengguna secara private
    private String phone; // Menyimpan nomor telepon pengguna secara private
    private Address address; // Menyimpan objek Address sebagai alamat pengguna

    public User(String userId, String name, // Constructor untuk menginisialisasi objek User
                String email, String phone,
                Address address) {
        this.userId = userId; // Mengisi atribut userId milik objek dengan nilai parameter
        this.name = name; // Mengisi atribut name milik objek dengan nilai parameter
        this.email = email; // Mengisi atribut email milik objek dengan nilai parameter
        this.phone = phone; // Mengisi atribut phone milik objek dengan nilai parameter
        this.address = address; // Mengisi atribut address milik objek dengan nilai parameter
    }

    public String getUserId() { // Getter untuk mengambil nilai userId
        return userId; // Mengembalikan nilai atribut userId
    }

    public String getName() { // Getter untuk mengambil nilai name
        return name; // Mengembalikan nilai atribut name
    }

    public String getEmail() { // Getter untuk mengambil nilai email
        return email; // Mengembalikan nilai atribut email
    }

    public String getPhone() { // Getter untuk mengambil nilai phone
        return phone; // Mengembalikan nilai atribut phone
    }

    public Address getAddress() { // Getter untuk mengambil objek Address milik pengguna
        return address; // Mengembalikan nilai atribut address
    }

    public void displayInfo() { // Method untuk menampilkan informasi dasar pengguna ke konsol
        System.out.println("ID      : " + userId); // Mencetak ID pengguna
        System.out.println("Name    : " + name); // Mencetak nama pengguna
        System.out.println("Email   : " + email); // Mencetak email pengguna
        System.out.println("Phone   : " + phone); // Mencetak nomor telepon pengguna
        System.out.println("Address : " + address); // Mencetak alamat pengguna (otomatis memanggil toString() dari Address)
    }
}
