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
public class Address { // Mendeklarasikan kelas publik bernama Address

    private String street; // Menyimpan data nama jalan (enkapsulasi private)
    private String city; // Menyimpan data nama kota
    private String province; // Menyimpan data nama provinsi
    private String postalCode; // Menyimpan data kode pos

    public Address(String street, String city, // Constructor untuk menginisialisasi objek Address
                   String province, String postalCode) {
        this.street = street; // Mengisi atribut street milik objek dengan nilai parameter
        this.city = city; // Mengisi atribut city milik objek dengan nilai parameter
        this.province = province; // Mengisi atribut province milik objek dengan nilai parameter
        this.postalCode = postalCode; // Mengisi atribut postalCode milik objek dengan nilai parameter
    }

    public String getStreet() { // Getter untuk mengambil nilai street
        return street; // Mengembalikan nilai atribut street
    }

    public String getCity() { // Getter untuk mengambil nilai city
        return city; // Mengembalikan nilai atribut city
    }

    public String getProvince() { // Getter untuk mengambil nilai province
        return province; // Mengembalikan nilai atribut province
    }

    public String getPostalCode() { // Getter untuk mengambil nilai postalCode
        return postalCode; // Mengembalikan nilai atribut postalCode
    }

    @Override // Menandakan method ini menimpa method bawaan kelas Object
    public String toString() { // Mengubah objek Address menjadi format String yang mudah dibaca
        return street + ", " + city + ", " // Menggabungkan seluruh atribut alamat menjadi satu baris teks
                + province + " " + postalCode;
    }
}
