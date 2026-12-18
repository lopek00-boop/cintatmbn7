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
public class Shipment { // Mendeklarasikan kelas publik Shipment untuk mencatat data pengiriman pesanan

    private String shipmentId; // Menyimpan ID unik pengiriman secara private
    private RentalOrder order; // Menyimpan objek RentalOrder yang dikirimkan
    private Address destination; // Menyimpan objek Address sebagai alamat tujuan pengiriman
    private String courier; // Menyimpan nama jasa ekspedisi/kurir secara private
    private String trackingNumber; // Menyimpan nomor resi pengiriman secara private

    public Shipment(String shipmentId, RentalOrder order, // Constructor untuk menginisialisasi objek Shipment
                    Address destination, String courier,
                    String trackingNumber) {

        this.shipmentId = shipmentId; // Mengisi atribut shipmentId milik objek dengan nilai parameter
        this.order = order; // Mengisi atribut order milik objek dengan nilai parameter
        this.destination = destination; // Mengisi atribut destination milik objek dengan nilai parameter
        this.courier = courier; // Mengisi atribut courier milik objek dengan nilai parameter
        this.trackingNumber = trackingNumber; // Mengisi atribut trackingNumber milik objek dengan nilai parameter
    }

    public String getShipmentId() { // Getter untuk mengambil nilai shipmentId
        return shipmentId; // Mengembalikan nilai atribut shipmentId
    }

    public String getTrackingNumber() { // Getter untuk mengambil nomor resi pengiriman
        return trackingNumber; // Mengembalikan nilai atribut trackingNumber
    }

    public void displayShipment() { // Method untuk menampilkan detail informasi pengiriman ke konsol
        System.out.println("Shipment ID : " + shipmentId); // Mencetak ID pengiriman
        System.out.println("Order ID    : " + order.getOrderId()); // Mencetak ID pesanan lewat method getOrderId() milik order
        System.out.println("Destination : " + destination); // Mencetak alamat tujuan (otomatis memanggil toString() dari Address)
        System.out.println("Courier     : " + courier); // Mencetak nama kurir/ekspedisi
        System.out.println("Tracking No : " + trackingNumber); // Mencetak nomor resi pengiriman
    }
}
