package TestPackages;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
// Nama : Cinta Tambunan 
// NIM  : 41425030 
import toysrent.*; // Mengimpor seluruh kelas dan enum dari package toysrent

public class ToysRentTest { // Mendeklarasikan kelas pengujian utama ToysRentTest

    public static void main(String[] args) { // Method utama untuk menjalankan seluruh skenario pengujian

        System.out.println("================================"); // Mencetak garis pembatas atas header pengujian
        System.out.println("       TOYS RENT TEST"); // Mencetak judul pengujian
        System.out.println("================================"); // Mencetak garis pembatas bawah header pengujian

        int passed = 0; // Menyimpan jumlah kasus uji yang berhasil (lulus)
        int failed = 0; // Menyimpan jumlah kasus uji yang gagal

        // Test 1: Membership Discount
        Address address = new Address( // Membuat objek Address untuk keperluan pengujian member
                "Jl. Merdeka", // Mengisi nama jalan
                "Balige", // Mengisi nama kota
                "Sumatera Utara", // Mengisi nama provinsi
                "22312" // Mengisi kode pos
        );

        Member member = new Member( // Membuat objek Member dengan level GOLD
                "M001", // Mengisi ID member
                "Cinta Tambunan", // Mengisi nama member
                "cinta@gmail.com", // Mengisi email member
                "081234567890", // Mengisi nomor telepon member
                address, // Mengaitkan objek Address
                MembershipLevel.GOLD // Menetapkan level GOLD (diskon seharusnya 0.15 / 15%)
        );

        if (member.getDiscount() == 0.15) { // Memeriksa apakah diskon member GOLD sesuai dengan 0.15
            System.out.println("Test 1: Membership Discount - PASSED"); // Mencetak status lulus untuk Test 1
            passed++; // Menambah hitungan pengujian yang berhasil
        } else { // Dijalankan jika nilai diskon tidak sesuai harapan
            System.out.println("Test 1: Membership Discount - FAILED"); // Mencetak status gagal untuk Test 1
            failed++; // Menambah hitungan pengujian yang gagal
        }

        // Test 2: Rental Price
        RentalRate rate = new RentalRate(15000, 1); // Membuat tarif sewa 15000 per hari dengan minimal sewa 1 hari

        if (rate.calculateCost(3) == 45000) { // Memeriksa apakah biaya sewa 3 hari bernilai 45000 (15000 * 3)
            System.out.println("Test 2: Rental Price - PASSED"); // Mencetak status lulus untuk Test 2
            passed++; // Menambah hitungan pengujian yang berhasil
        } else { // Dijalankan jika perhitungan harga sewa tidak sesuai harapan
            System.out.println("Test 2: Rental Price - FAILED"); // Mencetak status gagal untuk Test 2
            failed++; // Menambah hitungan pengujian yang gagal
        }

        // Test 3: Item Stock
        Category category = new Category( // Membuat objek Category untuk item pengujian
                "C001", // Mengisi ID kategori
                "Educational Toys", // Mengisi nama kategori
                "Learning toys" // Mengisi deskripsi kategori
        );

        PhysicalItem item = new PhysicalItem( // Membuat objek PhysicalItem dengan stok awal 10
                "T001", // Mengisi ID item
                "LEGO", // Mengisi nama item
                category, // Mengaitkan objek Category
                10, // Mengisi stok awal 10 unit
                rate // Mengaitkan objek RentalRate
        );

        item.rentItem(2); // Menyewa 2 unit item sehingga stok seharusnya berkurang menjadi 8

        if (item.getStock() == 8) { // Memeriksa apakah sisa stok item benar-benar menjadi 8
            System.out.println("Test 3: Item Stock - PASSED"); // Mencetak status lulus untuk Test 3
            passed++; // Menambah hitungan pengujian yang berhasil
        } else { // Dijalankan jika sisa stok tidak sesuai harapan
            System.out.println("Test 3: Item Stock - FAILED"); // Mencetak status gagal untuk Test 3
            failed++; // Menambah hitungan pengujian yang gagal
        }

        // Test 4: Order Status
        RentalOrder order = new RentalOrder("ORD001", member); // Membuat pesanan baru untuk member

        if (order.getStatus() == OrderStatus.PENDING) { // Memeriksa apakah status awal pesanan otomatis PENDING
            System.out.println("Test 4: Order Status - PASSED"); // Mencetak status lulus untuk Test 4
            passed++; // Menambah hitungan pengujian yang berhasil
        } else { // Dijalankan jika status awal pesanan bukan PENDING
            System.out.println("Test 4: Order Status - FAILED"); // Mencetak status gagal untuk Test 4
            failed++; // Menambah hitungan pengujian yang gagal
        }

        // Test 5: Review Rating
        try { // Mencoba membuat objek Review dengan rating valid (5)
            Review review = new Review( // Menginstansiasi Review dengan rating 5 (dalam rentang 1-5)
                    "REV001", // Mengisi ID review
                    member, // Mengaitkan objek Member
                    item, // Mengaitkan objek PhysicalItem (turunan Item)
                    5, // Mengisi rating bintang 5
                    "Very good toy!" // Mengisi komentar ulasan
            );

            System.out.println("Test 5: Review Rating - PASSED"); // Mencetak status lulus jika pembuatan Review berhasil tanpa error
            passed++; // Menambah hitungan pengujian yang berhasil

        } catch (IllegalArgumentException e) { // Menangkap exception jika rating tidak valid (di luar 1-5)
            System.out.println("Test 5: Review Rating - FAILED"); // Mencetak status gagal untuk Test 5
            failed++; // Menambah hitungan pengujian yang gagal
        }

        // Test Result
        System.out.println("\n================================"); // Mencetak garis pembatas rekap hasil tes
        System.out.println("           TEST RESULT"); // Mencetak judul rekap hasil tes
        System.out.println("================================"); // Mencetak garis pembatas bawah judul rekap
        System.out.println("Passed : " + passed); // Mencetak total pengujian yang berhasil
        System.out.println("Failed : " + failed); // Mencetak total pengujian yang gagal
        System.out.println("Total  : " + (passed + failed)); // Mencetak total seluruh pengujian yang dijalankan
        System.out.println("================================"); // Mencetak garis pembatas penutup
    }
}