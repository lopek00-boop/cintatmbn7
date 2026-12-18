/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package toysrent;

import java.io.IOException;

/**
 *
 * @author ASUS
 */
public class Main {

    // Method utama yang dijalankan pertama kali oleh program
    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("==========================================");
        System.out.println("             TOYS RENT SYSTEM");
        System.out.println("==========================================");

        // 1. Membuat alamat
        Address address = new Address(
                "Jl. Sisingamangaraja",
                "Balige",
                "Sumatera Utara",
                "22312"
        );

        // 2. Membuat member
        Member member = new Member(
                "M001",
                "Cinta Tambunan",
                "cinta@gmail.com",
                "081234567890",
                address,
                MembershipLevel.GOLD
        );

        // 3. Membuat admin
        Admin admin = new Admin(
                "A001",
                "Admin ToysRent",
                "admin@toysrent.com",
                "081234567891",
                address
        );

        // 4. Membuat kategori mainan
        Category category = new Category(
                "C001",
                "Educational Toys",
                "Educational toys for children"
        );

        // 5. Membuat tarif penyewaan
        RentalRate rate = new RentalRate(15000, 1);

        // 6. Membuat item mainan menggunakan polymorphism
        Item item = new PhysicalItem(
                "T001",
                "LEGO Building Blocks",
                category,
                10,
                rate
        );

        // 7. Membuat pesanan
        RentalOrder order = new RentalOrder("ORD001", member);

        // 8. Menentukan jumlah dan lama penyewaan
        int quantity = 2;
        int rentalDays = 3;

        /**
         * EXCEPTION HANDLING
         * Menangani kesalahan saat proses penyewaan.
         */
        try {

            // Menyewa item sesuai quantity
            item.rentItem(quantity);

            // Membuat rincian pesanan jika penyewaan berhasil
            OrderLine orderLine = new OrderLine(
                    item,
                    quantity,
                    rentalDays
            );

            // Menambahkan rincian ke pesanan
            order.addOrderLine(orderLine);

            // Mengubah status pesanan
            order.setStatus(OrderStatus.CONFIRMED);

            System.out.println("Penyewaan berhasil dilakukan.");

        } catch (RentalException e) {

            // Menampilkan pesan apabila terjadi kesalahan penyewaan
            System.out.println("Penyewaan gagal: " + e.getMessage());
        }

        // 9. Membuat data pengiriman
        Shipment shipment = new Shipment(
                "SHP001",
                order,
                address,
                "JNE",
                "JNE123456789"
        );

        // 10. Membuat data pengembalian
        ReturnRecord returnRecord = new ReturnRecord(
                "RET001",
                order,
                "30-11-2026",
                "Good Condition",
                0
        );

        // 11. Membuat chat
        ChatMessage chat = new ChatMessage(
                "MSG001",
                member,
                admin,
                "Hello, I want to rent LEGO toys.",
                "25-11-2026 20:00"
        );

        // 12. Membuat review
        Review review = new Review(
                "REV001",
                member,
                item,
                5,
                "The toy is very good and fun!"
        );

        // ==================================
        // MENAMPILKAN HASIL PROGRAM
        // ==================================

        System.out.println("\n--- MEMBER INFORMATION ---");
        member.displayInfo();

        System.out.println("\n--- ADMIN INFORMATION ---");
        admin.displayInfo();

        System.out.println("\n--- TOY INFORMATION ---");
        item.displayItem();

        System.out.println("\n--- RENTAL ORDER ---");
        order.displayOrder();

        System.out.println("\n--- SHIPMENT INFORMATION ---");
        shipment.displayShipment();

        System.out.println("\n--- RETURN INFORMATION ---");
        returnRecord.displayReturn();

        System.out.println("\n--- CHAT MESSAGE ---");
        chat.displayMessage();

        System.out.println("\n--- CUSTOMER REVIEW ---");
        review.displayReview();

        System.out.println("\n--- REMAINING STOCK ---");
        System.out.println("Stock: " + item.getStock());

        /**
         * I/O STREAM
         * Menyimpan data pesanan ke file teks
         * dan membaca kembali data yang tersimpan.
         */
        System.out.println("\n--- I/O STREAM ---");

        // Membuat objek fileStorage untuk mengelola file
        fileStorage fileStorage = new fileStorage();

        // Menentukan nama file penyimpanan
        String fileName = "toysrent_data.txt";

        // Menyimpan informasi order ke file
        String orderData = "Order ID: " + order.getOrderId()
                + " | Member: " + member.getName()
                + " | Total: Rp " + order.calculateTotal();
        fileStorage.saveData(fileName, orderData);
        System.out.println("Data berhasil disimpan ke file.");
        // Membaca isi file
        System.out.println("\nData yang tersimpan:");
        fileStorage.readData(fileName);

        /**
         * MULTITHREADING
         * Menjalankan dua notifikasi dengan thread berbeda.
         */
        System.out.println("\n--- MULTITHREADING ---");

        // Membuat thread notifikasi kepada member
        RentalNotificationThread thread1 =
                new RentalNotificationThread(
                        "Notifikasi kepada member: pesanan telah dikonfirmasi."
                );

        // Membuat thread notifikasi kepada admin
        RentalNotificationThread thread2 =
                new RentalNotificationThread(
                        "Notifikasi kepada admin: pesanan baru diterima."
                );

        // Menjalankan thread pertama
        thread1.start();

        // Menjalankan thread kedua
        thread2.start();

        // Menunggu kedua thread selesai
        thread1.join(); // Menangani jika main thread mengalami interrupt
        // Mengembalikan status interrupt
        thread2.join();
        System.out.println("Semua notifikasi selesai diproses.");

        System.out.println("\n==========================================");
        System.out.println("        TOYS RENT SYSTEM COMPLETED");
        System.out.println("==========================================");
    }

}
