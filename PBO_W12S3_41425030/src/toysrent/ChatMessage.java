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
public class ChatMessage { // Mendeklarasikan kelas publik bernama ChatMessage untuk data pesan obrolan

    private String messageId; // Menyimpan ID unik pesan secara private
    private User sender; // Menyimpan objek User pengirim pesan
    private User receiver; // Menyimpan objek User penerima pesan
    private String message; // Menyimpan isi teks pesan secara private
    private String timestamp; // Menyimpan waktu pengiriman pesan secara private

    public ChatMessage(String messageId, User sender, // Constructor untuk menginisialisasi objek ChatMessage
                       User receiver, String message,
                       String timestamp) {

        this.messageId = messageId; // Mengisi atribut messageId milik objek dengan nilai parameter
        this.sender = sender; // Mengisi atribut sender milik objek dengan nilai parameter
        this.receiver = receiver; // Mengisi atribut receiver milik objek dengan nilai parameter
        this.message = message; // Mengisi atribut message milik objek dengan nilai parameter
        this.timestamp = timestamp; // Mengisi atribut timestamp milik objek dengan nilai parameter
    }

    public void displayMessage() { // Method untuk menampilkan detail pesan ke konsol
        System.out.println("Message ID : " + messageId); // Mencetak ID pesan
        System.out.println("From       : " + sender.getName()); // Mencetak nama pengirim lewat method getName() milik sender
        System.out.println("To         : " + receiver.getName()); // Mencetak nama penerima lewat method getName() milik receiver
        System.out.println("Message    : " + message); // Mencetak isi pesan
        System.out.println("Time       : " + timestamp); // Mencetak waktu pengiriman pesan
    }
}
