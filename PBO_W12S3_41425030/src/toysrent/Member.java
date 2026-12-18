/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;

/**
 *
 * @author ASUS
 */
public class Member extends User { // Mendeklarasikan kelas Member sebagai turunan (subclass) dari kelas User

    private MembershipLevel membershipLevel; // Menyimpan level keanggotaan member secara private

    public Member(String userId, String name, // Constructor untuk menginisialisasi objek Member
                  String email, String phone,
                  Address address,
                  MembershipLevel membershipLevel) {

        super(userId, name, email, phone, address); // Memanggil constructor kelas induk (User) untuk mengisi data dasar
        this.membershipLevel = membershipLevel; // Mengisi atribut membershipLevel milik objek dengan nilai parameter
    }

    public MembershipLevel getMembershipLevel() { // Getter untuk mengambil level keanggotaan member
        return membershipLevel; // Mengembalikan nilai membershipLevel
    }

    public double getDiscount() { // Method untuk menentukan persentase diskon berdasarkan level member
        switch (membershipLevel) { // Memeriksa nilai membershipLevel menggunakan percabangan switch
            case BRONZE: // Jika level BRONZE
                return 0.05; // Mengembalikan diskon 5% (0.05)
            case SILVER: // Jika level SILVER
                return 0.10; // Mengembalikan diskon 10% (0.10)
            case GOLD: // Jika level GOLD
                return 0.15; // Mengembalikan diskon 15% (0.15)
            case PLATINUM: // Jika level PLATINUM
                return 0.20; // Mengembalikan diskon 20% (0.20)
            default: // Jika tidak cocok dengan kasus di atas
                return 0; // Mengembalikan diskon 0 (tidak ada diskon)
        }
    }

    @Override // Menandakan method ini menimpa (override) method displayInfo() dari kelas User
    public void displayInfo() { // Method untuk menampilkan informasi lengkap member ke konsol
        super.displayInfo(); // Memanggil displayInfo() milik kelas induk (User) untuk mencetak data dasar
        System.out.println("Membership : " + membershipLevel); // Mencetak level keanggotaan member
        System.out.println("Discount   : " + (getDiscount() * 100) + "%"); // Mencetak persentase diskon dalam bentuk persen
    }
}