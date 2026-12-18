/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package toko_jdbc;

/**
 *
 * @author ASUS
 */
import java.sql.*; // Mengimpor kelas JDBC untuk menghubungkan Java ke database

public class koneksiPostgres { // Kelas khusus untuk mengatur koneksi ke PostgreSQL
    private static final String DB_DRIVER = "org.postgresql.Driver"; // Nama kelas driver JDBC PostgreSQL
    private static final String DB_CONNECTION = "jdbc:postgresql://localhost:5432/db_toko"; // Alamat URL database db_toko di port 5432
    private static final String DB_USER = "postgres"; // Username default PostgreSQL
    private static final String DB_PASSWORD = "tmbncintA72_"; // Password PostgreSQL (sesuaikan dengan password sql) 

    public static Connection getDBConnection() throws SQLException { // Method untuk membuat dan mengembalikan objek koneksi
        Connection connection = null; // Menyiapkan variabel koneksi awal bernilai null
        try { // Mencoba memuat driver PostgreSQL
            Class.forName(DB_DRIVER); // Memuat kelas driver ke memori
        } catch (ClassNotFoundException exception) { // Menangkap error jika driver tidak ditemukan
            System.out.println("Driver tidak ditemukan " + exception); // Menampilkan pesan error driver
        }
        try { // Mencoba menyambungkan ke database PostgreSQL
            connection = DriverManager.getConnection(DB_CONNECTION, DB_USER, DB_PASSWORD); // Membuka koneksi dengan URL, user, dan password
            System.out.println("Koneksi Berhasil"); // Menampilkan pesan jika koneksi sukses
            return connection; // Mengembalikan objek koneksi yang berhasil dibuat
        } catch (SQLException exception) { // Menangkap error jika gagal terhubung ke database
            System.out.println("Koneksi Gagal " + exception); // Menampilkan pesan error koneksi
        }
        return connection; // Mengembalikan connection (bisa null jika gagal)
    }
}
