/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.praktikum.tiket;

/**
 *
 * @author ASUS
 */

// Nama : Cinta Tambunan 
// NIM  : 41425030 
public class TiketKereta {
    private String kodeKereta;
    private String rute;
    private int harga;
    private int sisaKursi;

    public TiketKereta(String kodeKereta, String rute, int harga, int sisaKursi) {
        if (kodeKereta == null || kodeKereta.isBlank()) {
            throw new IllegalArgumentException("Kode kereta tidak boleh kosong");
        }
        if (rute == null || rute.isBlank()) {
            throw new IllegalArgumentException("Rute tidak boleh kosong");
        }
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga tiket harus lebih dari 0");
        }
        if (sisaKursi < 0) {
            throw new IllegalArgumentException("Sisa kursi tidak boleh negatif");
        }
        this.kodeKereta = kodeKereta.trim();
        this.rute = rute.trim();
        this.harga = harga;
        this.sisaKursi = sisaKursi;
    }

    public void pesanKursi(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah kursi yang dipesan harus lebih dari 0");
        }
        if (jumlah > this.sisaKursi) {
            throw new IllegalStateException("Sisa kursi tidak mencukupi");
        }
        this.sisaKursi -= jumlah;
    }

    public void tambahKursi(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah penambahan kursi harus lebih dari 0");
        }
        this.sisaKursi += jumlah;
    }

    public int getSisaKursi() {
        return sisaKursi;
    }

    public int getHarga() {
        return harga;
    }
}

// Catatan poin no. 6: Aturan batas kapasitas maksimum kursi saat tambahKursi() dipanggil belum diuji