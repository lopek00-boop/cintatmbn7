/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toko_jdbc;

/**
 *
 * @author ASUS
 */

import java.sql.*; // Mengimpor semua kelas JDBC untuk akses database
import java.sql.SQLException; // Mengimpor kelas untuk menangani error SQL

public class  JavaToPostgreSQL{ // Kelas utama program

    static Connection conn; // Menyimpan objek koneksi ke database
    static PreparedStatement stmt; // Menyimpan perintah SQL yang siap dijalankan
    static ResultSet resultSet; // Menyimpan hasil data dari query SELECT

    koneksiPostgres postgresConn = new koneksiPostgres(); // Membuat objek kelas koneksi

    public static void main(String[] args) {
        try {
            tampil_barang();// Memanggil method untuk menampilkan data barang
        } catch (Exception ex) { // Menangkap error umum jika terjadi masalah
            System.out.print(ex); // Mencetak pesan error ke layar 
        }
    }

static void tampil_barang() throws SQLException { // Method untuk mengambil & menampilkan isi tabel barang
        try { // Blok utama proses ambil data
            conn = koneksiPostgres.getDBConnection(); // Membuka koneksi ke PostgreSQL
            conn.setAutoCommit(false); // Mematikan auto-commit transaksi sementara

            String query = "SELECT * FROM barang"; // query untuk mengambil semua data di tabel barang
            stmt = conn.prepareStatement(query); // Menyiapkan query ke database
            resultSet = stmt.executeQuery(); // Menjalankan query  dan menyimpan hasilnya

            int i = 0; // menghitung jumlah baris data barang
            System.out.println("========================================="); // Garis pembatas atas
            System.out.println("DAFTAR BARANG"); // Judul daftar barang
            System.out.println("========================================="); // Garis pembatas bawah judul

            while (resultSet.next()) { // Mengulang selama masih ada baris data berikutnya
                System.out.println("Kode barang: " + resultSet.getString(1)); // Cetak kolom ke-1 (kode)
                System.out.println("Nama barang: " + resultSet.getString(2)); // Cetak kolom ke-2 (nama)
                System.out.println("Kategori   : " + resultSet.getString(3)); // Cetak kolom ke-3 (kategori)
                System.out.println("Harga beli : " + resultSet.getString(4)); // Cetak kolom ke-4 (hargabeli)
                System.out.println("Harga jual : " + resultSet.getString(5)); // Cetak kolom ke-5 (hargajual)
                System.out.println("Stok       : " + resultSet.getString(6)); // Cetak kolom ke-6 (stok)
                System.out.println("-----------------------------------------"); // Garis pemisah antar barang
                i++; // Menambah hitungan barang sebanyak 1
            }
            System.out.println("Jumlah barang: " + i); // Menampilkan total barang yang tercetak
            System.out.println("========================================="); // Garis penutup tampilan

        } catch (SQLException exception) { // Menangkap error khusus saat akses database/SQL
            System.out.println(exception); // Menampilkan pesan error SQL
        } finally { // Blok yang selalu dijalankan baik sukses maupun error
            if (null != resultSet) { // mengecek apakah resultSet masih terbuka
                resultSet.close(); // Menutup resultSet agar tidak boros memori
            }
            if (null != stmt) { // mengecek apakah stmt masih terbuka
                stmt.close(); // Menutup PreparedStatement
            }
            if (null != conn) { // menegcek apakah conn masih terbuka
                conn.close(); // Menutup koneksi database
            }
        }
    }
} 
