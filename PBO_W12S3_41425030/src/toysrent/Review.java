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
public class Review { // Mendeklarasikan kelas publik Review untuk menyimpan ulasan pelanggan terhadap mainan

    private String reviewId; // Menyimpan ID unik ulasan secara private
    private Member member; // Menyimpan objek Member yang memberikan ulasan
    private Item item; // Menyimpan objek Item yang diulas
    private int rating; // Menyimpan nilai rating bintang (1 sampai 5)
    private String comment; // Menyimpan isi komentar ulasan secara private

    public Review(String reviewId, Member member, // Constructor untuk menginisialisasi objek Review
                  Item item, int rating, String comment) {

        if (rating < 1 || rating > 5) { // Memvalidasi agar nilai rating berada dalam rentang 1 hingga 5
            throw new IllegalArgumentException( // Melempar exception jika rating berada di luar rentang 1-5
                    "Rating must be between 1 and 5."
            );
        }

        this.reviewId = reviewId; // Mengisi atribut reviewId milik objek dengan nilai parameter
        this.member = member; // Mengisi atribut member milik objek dengan nilai parameter
        this.item = item; // Mengisi atribut item milik objek dengan nilai parameter
        this.rating = rating; // Mengisi atribut rating milik objek dengan nilai parameter
        this.comment = comment; // Mengisi atribut comment milik objek dengan nilai parameter
    }

    public void displayReview() { // Method untuk menampilkan detail ulasan ke konsol
        System.out.println("Review ID : " + reviewId); // Mencetak ID ulasan
        System.out.println("Member    : " + member.getName()); // Mencetak nama member pemberi ulasan lewat method getName()
        System.out.println("Item      : " + item.getItemName()); // Mencetak nama mainan yang diulas lewat method getItemName()
        System.out.println("Rating    : " + rating + "/5"); // Mencetak nilai rating dalam format skala 5
        System.out.println("Comment   : " + comment); // Mencetak isi komentar ulasan
    }
}
