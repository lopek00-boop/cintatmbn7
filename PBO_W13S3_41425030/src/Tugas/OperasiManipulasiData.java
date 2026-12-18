/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas;

/**
 *
 * @author ASUS
 */
// Nama : Cinta Tambunan 
// NIM  : 41425030 
// Prodi : DIV TEKNOLOGI REKAYASA PERANGKAT LUNAK
import java.sql.Connection; // Mengimpor kelas koneksi JDBC
import java.sql.PreparedStatement; // Mengimpor kelas statement SQL berparameter
import java.sql.ResultSet; // Mengimpor kelas penampung hasil query SELECT
import java.sql.SQLException; // Mengimpor kelas penanganan error SQL
import java.util.Scanner; // Mengimpor Scanner untuk membaca input dari console

public class OperasiManipulasiData { // Kelas utama penyatuan operasi CRUD barang 

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Membuat objek Scanner untuk membaca input pengguna
        int pilihan = -1; // Menyimpan nomor menu yang dipilih

        while (pilihan != 0) { // Perulangan menu berjalan sampai pengguna memilih 0 (Keluar)
            System.out.println("\n=== MENU OPERASI MANIPULASI DATA BARANG ==="); // Header menu utama
            System.out.println("1. Cari berdasarkan Kode barang"); // Menjalankan fitur nomor 1
            System.out.println("2. Cari berdasarkan Nama barang"); // Menjalankan fitur nomor 2
            System.out.println("3. Tambah data barang"); // Menjalankan fitur nomor 3 (INSERT)
            System.out.println("4. Ubah data barang"); // Menjalankan fitur nomor 4 (UPDATE)
            System.out.println("5. Hapus data barang"); // Menjalankan fitur nomor 5 (DELETE)
            System.out.println("0. Keluar"); // Keluar dari program
            System.out.print("Pilih menu: "); // Meminta input nomor menu

            try {
                pilihan = Integer.parseInt(scanner.nextLine().trim()); // Mengubah input pilihan menjadi bilangan bulat
            } catch (NumberFormatException ex) { // Menangkap input yang bukan angka bulat
                System.out.println("Pilihan menu harus berupa angka."); // Pesan validasi menu
                continue; // Melanjutkan ke iterasi loop berikutnya
            }

            try {
                switch (pilihan) { // Memilih aksi sesuai nomor menu
                    case 1 -> cariBerdasarkanKode(scanner); // Cari & tampilkan berdasarkan kode barang
                    case 2 -> cariBerdasarkanNama(scanner); // Cari & tampilkan berdasarkan nama barang
                    case 3 -> tambahBarang(scanner); // Tambah data barang baru
                    case 4 -> ubahBarang(scanner); // Ubah data barang berdasarkan kode
                    case 5 -> hapusBarang(scanner); // Hapus data barang berdasarkan kode
                    case 0 -> System.out.println("Program selesai."); // Mengakhiri program
                    default -> System.out.println("Pilihan tidak tersedia."); // Jika nomor menu di luar daftar
                }
            } catch (SQLException ex) { // Menangkap error saat eksekusi SQL/database
                System.out.println("Error SQL: " + ex.getMessage()); // Menampilkan detail pesan error SQL
            }
        }

        scanner.close(); // Menutup Scanner setelah program berakhir
    }

    // Nomor  1: Mencari dan menampilkan data barang berdasarkan Kode barang
    static void cariBerdasarkanKode(Scanner scanner) throws SQLException {
        Connection conn = null; // Menyimpan koneksi ke PostgreSQL
        PreparedStatement stmt = null; // Menyimpan query SELECT berparameter
        ResultSet resultSet = null; // Menyimpan hasil data dari database

        System.out.print("Input Kode barang : "); // Format untuk input sesuai soal nomor 1
        String kodeInput = scanner.nextLine().trim(); // Membaca input kode barang

        try {
            conn = koneksiPostgres.getDBConnection(); // Membuka koneksi database
            if (conn == null) { // Menghentikan proses jika koneksi gagal
                System.out.println("Koneksi ke database tidak tersedia."); // Pesan koneksi gagal
                return; // Keluar dari method
            }

            String query = "SELECT kode, nama, kategori, hargabeli, hargajual, stok " +
                           "FROM barang WHERE kode = ?"; // Query mencari barang dengan kode yang cocok persis
            stmt = conn.prepareStatement(query); // Menyiapkan query ke database
            stmt.setString(1, kodeInput); // Mengisi parameter tanda tanya (?) dengan kodeInput
            resultSet = stmt.executeQuery(); // Menjalankan query dan mengambil hasil

            cetakDaftarBarang(resultSet); // Mencetak hasil sesuai format DAFTAR BARANG
        } finally {
            tutupResource(resultSet, stmt, conn); // Menutup ResultSet, PreparedStatement, dan Connection
        }
    }

    // Nomor 2: Mencari dan menampilkan data barang berdasarkan Nama barang
    static void cariBerdasarkanNama(Scanner scanner) throws SQLException {
        Connection conn = null; // Menyimpan koneksi ke PostgreSQL
        PreparedStatement stmt = null; // Menyimpan query SELECT berparameter
        ResultSet resultSet = null; // Menyimpan hasil data dari database

        System.out.print("Input Nama barang : "); // Format prompt input sesuai soal nomor 2
        String namaInput = scanner.nextLine().trim(); // Membaca kata kunci nama barang

        try {
            conn = koneksiPostgres.getDBConnection(); // Membuka koneksi database
            if (conn == null) { // Menghentikan proses jika koneksi gagal
                System.out.println("Koneksi ke database tidak tersedia."); // Pesan koneksi gagal
                return; // Keluar dari method
            }

            String query = "SELECT kode, nama, kategori, hargabeli, hargajual, stok " +
                           "FROM barang WHERE nama ILIKE ?"; // ILIKE mencari kata kunci tanpa membedakan huruf besar/kecil
            stmt = conn.prepareStatement(query); // Menyiapkan query ke database
            stmt.setString(1, "%" + namaInput + "%"); // Menambahkan wildcard % agar cocok dengan potongan nama
            resultSet = stmt.executeQuery(); // Menjalankan query dan mengambil hasil

            cetakDaftarBarang(resultSet); // Mencetak hasil sesuai format DAFTAR BARANG
        } finally {
            tutupResource(resultSet, stmt, conn); // Menutup ResultSet, PreparedStatement, dan Connection
        }
    }

    // Nomor 3: Menambahkan data barang baru ke tabel barang (CREATE)
    static void tambahBarang(Scanner scanner) throws SQLException {
        Connection conn = null; // Menyimpan koneksi ke PostgreSQL
        PreparedStatement stmt = null; // Menyimpan query INSERT berparameter

        try {
            System.out.print("Input Kode barang : "); // Meminta kode barang baru
            String kode = scanner.nextLine().trim(); // Membaca kode barang

            System.out.print("Input Nama barang : "); // Meminta nama barang baru
            String nama = scanner.nextLine().trim(); // Membaca nama barang

            System.out.print("Input Kategori    : "); // Meminta kategori barang
            String kategori = scanner.nextLine().trim(); // Membaca kategori

            System.out.print("Input Harga beli  : "); // Meminta harga beli
            double hargaBeli = Double.parseDouble(scanner.nextLine().trim()); // Konversi input ke double

            System.out.print("Input Harga jual  : "); // Meminta harga jual
            double hargaJual = Double.parseDouble(scanner.nextLine().trim()); // Konversi input ke double

            System.out.print("Input Stok        : "); // Meminta stok barang
            int stok = Integer.parseInt(scanner.nextLine().trim()); // Konversi input ke int

            conn = koneksiPostgres.getDBConnection(); // Membuka koneksi database
            if (conn == null) { // Menghentikan proses jika koneksi gagal
                System.out.println("Koneksi ke database tidak tersedia."); // Pesan koneksi gagal
                return; // Keluar dari method
            }

            conn.setAutoCommit(false); // Memulai transaksi secara manual

            String query = "INSERT INTO barang (kode, nama, kategori, hargabeli, hargajual, stok) " +
                           "VALUES (?, ?, ?, ?, ?, ?)"; // Query tambah data barang
            stmt = conn.prepareStatement(query); // Menyiapkan query INSERT
            stmt.setString(1, kode); // Mengisi parameter kode
            stmt.setString(2, nama); // Mengisi parameter nama
            stmt.setString(3, kategori); // Mengisi parameter kategori
            stmt.setDouble(4, hargaBeli); // Mengisi parameter harga beli
            stmt.setDouble(5, hargaJual); // Mengisi parameter harga jual
            stmt.setInt(6, stok); // Mengisi parameter stok

            int rowsAffected = stmt.executeUpdate(); // Menjalankan INSERT ke database
            conn.commit(); // Menyimpan perubahan secara permanen

            System.out.println(rowsAffected > 0 ? "Data berhasil ditambahkan." : "Data gagal ditambahkan."); // Menampilkan status
        } catch (NumberFormatException ex) { // Menangkap kesalahan format angka pada harga/stok
            System.out.println("Format angka tidak valid: " + ex.getMessage()); // Pesan error format angka
        } catch (SQLException ex) { // Menangkap error SQL (misal kode sudah terpakai)
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ignored) {} // Membatalkan transaksi jika gagal
            }
            throw ex; // Melempar kembali SQLException
        } finally {
            tutupResource(null, stmt, conn); // Menutup PreparedStatement dan Connection
        }
    }

    // Nomor 4 Mengubah data barang berdasarkan Kode barang (UPDATE)
    static void ubahBarang(Scanner scanner) throws SQLException {
        Connection conn = null; // Menyimpan koneksi ke PostgreSQL
        PreparedStatement stmt = null; // Menyimpan query UPDATE berparameter

        try {
            System.out.print("Input Kode barang yang diubah : "); // Meminta kode barang target
            String kode = scanner.nextLine().trim(); // Membaca kode barang

            System.out.print("Input Nama barang baru          : "); // Meminta nama barang baru
            String nama = scanner.nextLine().trim(); // Membaca nama barang baru

            System.out.print("Input Kategori baru             : "); // Meminta kategori baru
            String kategori = scanner.nextLine().trim(); // Membaca kategori baru

            System.out.print("Input Harga beli baru           : "); // Meminta harga beli baru
            double hargaBeli = Double.parseDouble(scanner.nextLine().trim()); // Konversi input ke double

            System.out.print("Input Harga jual baru           : "); // Meminta harga jual baru
            double hargaJual = Double.parseDouble(scanner.nextLine().trim()); // Konversi input ke double

            System.out.print("Input Stok baru                 : "); // Meminta stok baru
            int stok = Integer.parseInt(scanner.nextLine().trim()); // Konversi input ke int

            conn = koneksiPostgres.getDBConnection(); // Membuka koneksi database
            if (conn == null) { // Menghentikan proses jika koneksi gagal
                System.out.println("Koneksi ke database tidak tersedia."); // Pesan koneksi gagal
                return; // Keluar dari method
            }

            conn.setAutoCommit(false); // Memulai transaksi secara manual

            String query = "UPDATE barang SET nama = ?, kategori = ?, hargabeli = ?, hargajual = ?, stok = ? " +
                           "WHERE kode = ?"; // Query ubah data barang berdasarkan kode
            stmt = conn.prepareStatement(query); // Menyiapkan query UPDATE
            stmt.setString(1, nama); // Mengisi nama baru
            stmt.setString(2, kategori); // Mengisi kategori baru
            stmt.setDouble(3, hargaBeli); // Mengisi harga beli baru
            stmt.setDouble(4, hargaJual); // Mengisi harga jual baru
            stmt.setInt(5, stok); // Mengisi stok baru
            stmt.setString(6, kode); // Mengisi kondisi WHERE kode = ?

            int rowsAffected = stmt.executeUpdate(); // Menjalankan UPDATE ke database
            conn.commit(); // Menyimpan perubahan secara permanen

            if (rowsAffected > 0) { // Mengecek apakah data dengan kode tersebut ditemukan dan diubah
                System.out.println("Data barang dengan kode " + kode + " berhasil diubah."); // Pesan sukses
            } else {
                System.out.println("Data barang dengan kode " + kode + " tidak ditemukan."); // Pesan jika kode tidak ada
            }
        } catch (NumberFormatException ex) { // Menangkap kesalahan format angka pada harga/stok
            System.out.println("Format angka tidak valid: " + ex.getMessage()); // Pesan error format angka
        } catch (SQLException ex) { // Menangkap error SQL saat proses update
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ignored) {} // Membatalkan transaksi jika gagal
            }
            throw ex; // Melempar kembali SQLException
        } finally {
            tutupResource(null, stmt, conn); // Menutup PreparedStatement dan Connection
        }
    }

    // Nomor 5:  Menghapus data barang berdasarkan Kode barang (DELETE)
    static void hapusBarang(Scanner scanner) throws SQLException {
        Connection conn = null; // Menyimpan koneksi ke PostgreSQL
        PreparedStatement stmt = null; // Menyimpan query DELETE berparameter

        try {
            System.out.print("Input Kode barang yang dihapus : "); // Meminta kode barang yang ingin dihapus
            String kode = scanner.nextLine().trim(); // Membaca kode barang

            conn = koneksiPostgres.getDBConnection(); // Membuka koneksi database
            if (conn == null) { // Menghentikan proses jika koneksi gagal
                System.out.println("Koneksi ke database tidak tersedia."); // Pesan koneksi gagal
                return; // Keluar dari method
            }

            conn.setAutoCommit(false); // Memulai transaksi secara manual

            String query = "DELETE FROM barang WHERE kode = ?"; // Query hapus data barang berdasarkan kode
            stmt = conn.prepareStatement(query); // Menyiapkan query DELETE
            stmt.setString(1, kode); // Mengisi parameter kode barang

            int rowsAffected = stmt.executeUpdate(); // Menjalankan DELETE ke database
            conn.commit(); // Menyimpan perubahan penghapusan secara permanen

            if (rowsAffected > 0) { // Mengecek apakah ada baris yang terhapus
                System.out.println("Data barang dengan kode " + kode + " berhasil dihapus."); // Pesan sukses
            } else {
                System.out.println("Data barang dengan kode " + kode + " tidak ditemukan."); // Pesan jika kode tidak ada
            }
        } catch (SQLException ex) { // Menangkap error SQL saat proses hapus
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ignored) {} // Membatalkan transaksi jika gagal
            }
            throw ex; // Melempar kembali SQLException
        } finally {
            tutupResource(null, stmt, conn); // Menutup PreparedStatement dan Connection
        }
    }

    // untuk mencetak hasil ResultSet sesuai format tampilan pada soal
    private static void cetakDaftarBarang(ResultSet resultSet) throws SQLException {
        int i = 0; // Menghitung jumlah data barang yang ditemukan
        System.out.println("========================================="); // Garis pembatas atas
        System.out.println("DAFTAR BARANG"); // Judul daftar barang
        System.out.println("========================================="); // Garis pembatas judul

        while (resultSet.next()) { // Mengulang tiap baris hasil pencarian
            System.out.println("Kode barang : " + resultSet.getString("kode")); // Cetak kode barang
            System.out.println("Nama barang : " + resultSet.getString("nama")); // Cetak nama barang
            System.out.println("Kategori    : " + resultSet.getString("kategori")); // Cetak kategori
            System.out.println("Harga beli  : " + resultSet.getDouble("hargabeli")); // Cetak harga beli
            System.out.println("Harga jual  : " + resultSet.getDouble("hargajual")); // Cetak harga jual
            System.out.println("Stok        : " + resultSet.getDouble("stok")); // Cetak stok
            System.out.println("-----------------------------------------"); // Garis pemisah item
            i++; // Menambah jumlah barang yang tampil
        }

        System.out.println("Jumlah barang: " + i); // Cetak total barang
        System.out.println("========================================="); // Garis pembatas bawah
    }

    // untuk menutup resource JDBC secara aman
    private static void tutupResource(ResultSet rs, PreparedStatement stmt, Connection conn) {
        try {
            if (rs != null) {
                rs.close(); // Menutup ResultSet jika masih terbuka
            }
        } catch (SQLException ignored) {
        }
        try {
            if (stmt != null) {
                stmt.close(); // Menutup PreparedStatement jika masih terbuka
            }
        } catch (SQLException ignored) {
        }
        try {
            if (conn != null) {
                conn.close(); // Menutup Connection jika masih terbuka
            }
        } catch (SQLException ignored) {
        }
    }
}