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
import java.util.ArrayList; // Mengimpor kelas ArrayList untuk implementasi list dinamis
import java.util.List; // Mengimpor interface List untuk menyimpan daftar rincian pesanan

public class RentalOrder { // Mendeklarasikan kelas publik RentalOrder untuk merepresentasikan pesanan penyewaan

    private String orderId; // Menyimpan ID unik pesanan secara private
    private Member member; // Menyimpan objek Member yang melakukan penyewaan
    private List<OrderLine> orderLines; // Menyimpan daftar baris item yang disewa dalam pesanan ini
    private OrderStatus status; // Menyimpan status pesanan saat ini (menggunakan enum OrderStatus)

    public RentalOrder(String orderId, Member member) { // Constructor untuk menginisialisasi objek RentalOrder baru
        this.orderId = orderId; // Mengisi atribut orderId milik objek dengan nilai parameter
        this.member = member; // Mengisi atribut member milik objek dengan nilai parameter
        this.orderLines = new ArrayList<>(); // Menginisialisasi daftar orderLines kosong menggunakan ArrayList
        this.status = OrderStatus.PENDING; // Menetapkan status awal pesanan menjadi PENDING
    }

    public String getOrderId() { // Getter untuk mengambil nilai orderId
        return orderId; // Mengembalikan nilai atribut orderId
    }

    public Member getMember() { // Getter untuk mengambil objek Member penyewa
        return member; // Mengembalikan nilai atribut member
    }

    public OrderStatus getStatus() { // Getter untuk mengambil status pesanan saat ini
        return status; // Mengembalikan nilai atribut status
    }

    public void setStatus(OrderStatus status) { // Setter untuk mengubah status pesanan
        this.status = status; // Memperbarui atribut status dengan nilai parameter baru
    }

    public void addOrderLine(OrderLine line) { // Method untuk menambahkan satu baris item (OrderLine) ke pesanan
        if (line == null) { // Memeriksa apakah objek OrderLine yang diberikan bernilai null
            throw new IllegalArgumentException("Order line cannot be null."); // Melempar exception jika OrderLine bernilai null
        }

        orderLines.add(line); // Menambahkan objek OrderLine ke dalam list orderLines
    }

    public double calculateTotal() { // Method untuk menghitung total biaya pesanan setelah potongan diskon member
        double total = 0; // Menyiapkan variabel penampung total harga awal sebelum diskon

        for (OrderLine line : orderLines) { // Melakukan perulangan untuk setiap OrderLine di dalam pesanan
            total += line.calculateSubtotal(); // Menambahkan subtotal tiap baris ke total keseluruhan
        }

        return total - (total * member.getDiscount()); // Mengurangi total harga dengan nominal diskon sesuai level member
    }

    public void displayOrder() { // Method untuk menampilkan rincian lengkap pesanan ke konsol
        System.out.println("Order ID : " + orderId); // Mencetak ID pesanan
        System.out.println("Member   : " + member.getName()); // Mencetak nama member penyewa lewat method getName()
        System.out.println("Status   : " + status); // Mencetak status pesanan saat ini

        System.out.println("\nOrder Details:"); // Mencetak judul bagian rincian item pesanan

        for (OrderLine line : orderLines) { // Melakukan perulangan untuk menampilkan setiap item yang dipesan
            System.out.println(line.getItem().getItemName() // Mengambil dan mencetak nama item
                    + " | Quantity: " + line.getQuantity() // Mencetak jumlah unit yang disewa
                    + " | Days: " + line.getRentalDays() // Mencetak lama hari penyewaan
                    + " | Subtotal: Rp " + line.calculateSubtotal()); // Mencetak subtotal harga baris item tersebut
        }

        System.out.println("Total after discount: Rp " + calculateTotal()); // Mencetak total akhir pembayaran setelah diskon member
    }
}