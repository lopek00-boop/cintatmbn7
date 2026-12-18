/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package toysrent;

/**
 *
 * @author ASUS
 */
public class Main { // Mendeklarasikan kelas Main sebagai titik masuk (entry point) program

    public static void main(String[] args) { // Method utama yang otomatis dijalankan saat program dieksekusi

        System.out.println("=========================================="); // Mencetak garis pembatas atas header
        System.out.println("             TOYS RENT SYSTEM"); // Mencetak judul aplikasi
        System.out.println("=========================================="); // Mencetak garis pembatas bawah header

        // 1. Membuat alamat
        Address address = new Address( // Membuat objek Address berisi data alamat pengguna
                "Jl. Sisingamangaraja", // Mengisi atribut street
                "Balige", // Mengisi atribut city
                "Sumatera Utara", // Mengisi atribut province
                "22312" // Mengisi atribut postalCode
        );

        // 2. Membuat member
        Member member = new Member( // Membuat objek Member sebagai penyewa terdaftar
                "M001", // Mengisi ID member
                "Cinta Tambunan", // Mengisi nama member
                "cinta@gmail.com", // Mengisi email member
                "081234567890", // Mengisi nomor telepon member
                address, // Mengaitkan objek Address ke member
                MembershipLevel.GOLD // Menetapkan level keanggotaan GOLD
        );

        // 3. Membuat admin
        Admin admin = new Admin( // Membuat objek Admin pengelola sistem
                "A001", // Mengisi ID admin
                "Admin ToysRent", // Mengisi nama admin
                "admin@toysrent.com", // Mengisi email admin
                "081234567891", // Mengisi nomor telepon admin
                address // Mengaitkan objek Address ke admin
        );

        // 4. Membuat kategori
        Category category = new Category( // Membuat objek Category untuk mengelompokkan mainan
                "C001", // Mengisi ID kategori
                "Educational Toys", // Mengisi nama kategori
                "Educational toys for children" // Mengisi deskripsi kategori
        );

        // 5. Membuat tarif penyewaan
        RentalRate rate = new RentalRate(15000, 1); // Membuat objek RentalRate (tarif 15000 per 1 satuan waktu/hari)

        // 6. Membuat item mainan
        Item item = new PhysicalItem( // Membuat objek PhysicalItem bertipe referensi Item (polymorphism)
            "T001", // Mengisi ID item
            "LEGO Building Blocks", // Mengisi nama item
            category, // Mengaitkan objek Category ke item
            10, // Mengisi stok awal sebanyak 10 unit
            rate // Mengaitkan objek RentalRate ke item
        );

        // 7. Membuat pesanan
        RentalOrder order = new RentalOrder("ORD001", member); // Membuat objek RentalOrder dengan ID pesanan dan penyewa member

        // 8. Menambahkan item ke pesanan
        int quantity = 2; // Menentukan jumlah mainan yang ingin disewa (2 unit)
        int rentalDays = 3; // Menentukan lama hari penyewaan (3 hari)

        if (item.rentItem(quantity)) { // Mengecek dan memproses pengurangan stok jika quantity valid dan tersedia

            OrderLine orderLine = new OrderLine( // Membuat rincian baris pesanan untuk item yang disewa
                    item, // Mengaitkan item mainan
                    quantity, // Menyimpan jumlah unit yang disewa
                    rentalDays // Menyimpan durasi sewa dalam hari
            );

            order.addOrderLine(orderLine); // Menambahkan rincian item ke dalam pesanan utama

            order.setStatus(OrderStatus.CONFIRMED); // Mengubah status pesanan menjadi CONFIRMED

        } else { // Dijalankan jika stok tidak mencukupi atau jumlah tidak valid
            System.out.println("Stock is not available."); // Mencetak pesan stok tidak tersedia
        }

        // 9. Membuat data pengiriman
        Shipment shipment = new Shipment( // Membuat objek Shipment untuk mencatat pengiriman pesanan
                "SHP001", // Mengisi ID pengiriman
                order, // Mengaitkan objek RentalOrder yang dikirim
                address, // Mengaitkan alamat tujuan pengiriman
                "JNE", // Mengisi nama jasa ekspedisi
                "JNE123456789" // Mengisi nomor resi pengiriman
        );

        // 10. Membuat data pengembalian
        ReturnRecord returnRecord = new ReturnRecord( // Membuat objek ReturnRecord untuk mencatat pengembalian barang
                "RET001", // Mengisi ID pengembalian
                order, // Mengaitkan pesanan yang dikembalikan
                "30-11-2026", // Mengisi tanggal pengembalian
                "Good Condition", // Mengisi kondisi barang saat dikembalikan
                0 // Mengisi biaya denda (0)
        );

        // 11. Membuat chat
        ChatMessage chat = new ChatMessage( // Membuat objek ChatMessage untuk komunikasi antara member dan admin
                "MSG001", // Mengisi ID pesan
                member, // Menetapkan pengirim pesan (member)
                admin, // Menetapkan penerima pesan (admin)
                "Hello, I want to rent LEGO toys.", // Mengisi isi pesan
                "25-11-2026 20:00" // Mengisi waktu pengiriman pesan
        );

        // 12. Membuat review
        Review review = new Review( // Membuat objek Review untuk ulasan mainan dari member
                "REV001", // Mengisi ID review
                member, // Menetapkan pemberi ulasan (member)
                item, // Menetapkan item yang diulas
                5, // Mengisi rating bintang (5)
                "The toy is very good and fun!" // Mengisi komentar ulasan
        );

        // ==================================
        // MENAMPILKAN HASIL PROGRAM
        // ==================================

        System.out.println("\n--- MEMBER INFORMATION ---"); // Mencetak header informasi member
        member.displayInfo(); // Menampilkan detail data member

        System.out.println("\n--- ADMIN INFORMATION ---"); // Mencetak header informasi admin
        admin.displayInfo(); // Menampilkan detail data admin

        System.out.println("\n--- TOY INFORMATION ---"); // Mencetak header informasi mainan
        item.displayItem(); // Menampilkan detail data mainan

        System.out.println("\n--- RENTAL ORDER ---"); // Mencetak header informasi pesanan sewa
        order.displayOrder(); // Menampilkan detail pesanan sewa

        System.out.println("\n--- SHIPMENT INFORMATION ---"); // Mencetak header informasi pengiriman
        shipment.displayShipment(); // Menampilkan detail pengiriman

        System.out.println("\n--- RETURN INFORMATION ---"); // Mencetak header informasi pengembalian
        returnRecord.displayReturn(); // Menampilkan detail pengembalian

        System.out.println("\n--- CHAT MESSAGE ---"); // Mencetak header pesan obrolan
        chat.displayMessage(); // Menampilkan isi dan detail pesan

        System.out.println("\n--- CUSTOMER REVIEW ---"); // Mencetak header ulasan pelanggan
        review.displayReview(); // Menampilkan detail ulasan pelanggan

        System.out.println("\n--- REMAINING STOCK ---"); // Mencetak header sisa stok
        System.out.println("Stock: " + item.getStock()); // Mencetak jumlah stok mainan yang tersisa setelah disewa

        System.out.println("\n=========================================="); // Mencetak garis pembatas penutup
        System.out.println("        TOYS RENT SYSTEM COMPLETED"); // Mencetak pesan selesai eksekusi sistem
        System.out.println("=========================================="); // Mencetak garis pembatas bawah penutup
    }
}
