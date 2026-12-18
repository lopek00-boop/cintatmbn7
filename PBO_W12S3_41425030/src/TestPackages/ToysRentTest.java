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
// Mengimpor class dan enum yang dibutuhkan dari package toysrent
import toysrent.*;

public class ToysRentTest {

    // Method utama untuk menjalankan seluruh pengujian manual
    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       TOYS RENT TEST");
        System.out.println("================================");

        // Variabel untuk menghitung jumlah test yang berhasil dan gagal
        int passed = 0;
        int failed = 0;

        // ==================================
        // TEST 1: MEMBERSHIP DISCOUNT
        // ==================================

        // Membuat objek Address untuk pengujian member
        Address address = new Address(
                "Jl. Merdeka",
                "Balige",
                "Sumatera Utara",
                "22312"
        );

        // Membuat member dengan level keanggotaan GOLD
        Member member = new Member(
                "M001",
                "Cinta Tambunan",
                "cinta@gmail.com",
                "081234567890",
                address,
                MembershipLevel.GOLD
        );

        // Memeriksa diskon member GOLD sebesar 15%
        if (member.getDiscount() == 0.15) {

            System.out.println(
                    "Test 1: Membership Discount - PASSED"
            );

            // Menambah jumlah test yang berhasil
            passed++;

        } else {

            System.out.println(
                    "Test 1: Membership Discount - FAILED"
            );

            // Menambah jumlah test yang gagal
            failed++;
        }

        // ==================================
        // TEST 2: RENTAL PRICE
        // ==================================

        // Membuat tarif sewa 15000 dengan minimal 1 hari
        RentalRate rate = new RentalRate(15000, 1);

        // Memeriksa biaya sewa selama 3 hari
        if (rate.calculateCost(3) == 45000) {

            System.out.println(
                    "Test 2: Rental Price - PASSED"
            );

            passed++;

        } else {

            System.out.println(
                    "Test 2: Rental Price - FAILED"
            );

            failed++;
        }

        // ==================================
        // TEST 3: ITEM STOCK
        // ==================================

        // Membuat kategori item untuk pengujian
        Category category = new Category(
                "C001",
                "Educational Toys",
                "Learning toys"
        );

        // Membuat PhysicalItem dengan stok awal 10 unit
        PhysicalItem item = new PhysicalItem(
                "T001",
                "LEGO",
                category,
                10,
                rate
        );

        /**
         * Menguji pengurangan stok setelah penyewaan.
         * Method rentItem sekarang dapat menghasilkan RentalException,
         * sehingga proses pengujian harus menggunakan try-catch.
         */
        try {

            // Menyewa 2 unit item
            item.rentItem(2);

            // Memeriksa apakah stok berkurang menjadi 8
            if (item.getStock() == 8) {

                System.out.println(
                        "Test 3: Item Stock - PASSED"
                );

                passed++;

            } else {

                System.out.println(
                        "Test 3: Item Stock - FAILED"
                );

                failed++;
            }

        } catch (RentalException e) {

            // Menangani exception apabila proses penyewaan gagal
            System.out.println(
                    "Test 3: Item Stock - FAILED"
            );

            // Menampilkan pesan kesalahan
            System.out.println(
                    "Error: " + e.getMessage()
            );

            failed++;
        }

        // ==================================
        // TEST 4: ORDER STATUS
        // ==================================

        // Membuat pesanan baru untuk member
        RentalOrder order = new RentalOrder(
                "ORD001",
                member
        );

        // Memeriksa status awal pesanan yaitu PENDING
        if (order.getStatus() == OrderStatus.PENDING) {

            System.out.println(
                    "Test 4: Order Status - PASSED"
            );

            passed++;

        } else {

            System.out.println(
                    "Test 4: Order Status - FAILED"
            );

            failed++;
        }

        // ==================================
        // TEST 5: REVIEW RATING
        // ==================================

        // Menguji pembuatan review dengan rating valid
        try {

            // Membuat review dengan rating 5
            Review review = new Review(
                    "REV001",
                    member,
                    item,
                    5,
                    "Very good toy!"
            );

            // Jika review berhasil dibuat, test dinyatakan lulus
            System.out.println(
                    "Test 5: Review Rating - PASSED"
            );

            passed++;

        } catch (IllegalArgumentException e) {

            // Menangani kesalahan jika rating tidak valid
            System.out.println(
                    "Test 5: Review Rating - FAILED"
            );

            failed++;
        }

        // ==================================
        // TEST RESULT
        // ==================================

        // Menampilkan rekap hasil pengujian
        System.out.println("\n================================");
        System.out.println("           TEST RESULT");
        System.out.println("================================");

        // Menampilkan jumlah test yang berhasil
        System.out.println("Passed : " + passed);

        // Menampilkan jumlah test yang gagal
        System.out.println("Failed : " + failed);

        // Menampilkan jumlah seluruh test
        System.out.println("Total  : " + (passed + failed));

        System.out.println("================================");
    }
}