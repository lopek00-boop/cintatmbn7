/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.praktikum.tiket;

/**
 *
 * @author ASUS
 */

// Nama : Cinta Tambunan 
// NIM  : 41425030
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class TiketKeretaTest {

    private TiketKereta tiket;

    @BeforeEach
    void setUp() {
        tiket = new TiketKereta("KA-101", "Medan - Siantar", 50000, 20);
    }

    // --- 2 KASUS NORMAL ---

    @Test
    @DisplayName("Normal 1: Pesan kursi sesuai jumlah yang tersedia")
    void testPesanKursiNormal() {
        tiket.pesanKursi(4);
        assertEquals(16, tiket.getSisaKursi());
        assertEquals(50000, tiket.getHarga());
    }

    @Test
    @DisplayName("Normal 2: Tambah kursi dengan jumlah positif")
    void testTambahKursiNormal() {
        tiket.tambahKursi(10);
        assertEquals(30, tiket.getSisaKursi());
    }

    // --- 2 KASUS BATAS (BOUNDARY) ---

    @Test
    @DisplayName("Batas 1: Pesan seluruh sisa kursi hingga menjadi 0")
    void testPesanKursiHinggaHabis() {
        tiket.pesanKursi(20);
        assertEquals(0, tiket.getSisaKursi());
    }

    @Test
    @DisplayName("Batas 2: Pesan 1 kursi (batas minimum pemesanan valid)")
    void testPesanSatuKursi() {
        tiket.pesanKursi(1);
        assertEquals(19, tiket.getSisaKursi());
    }

    // --- 2 KASUS EXCEPTION ---

    @Test
    @DisplayName("Exception 1: Pesan kursi melebihi sisa kursi yang ada")
    void testPesanKursiMelebihiSisa() {
        assertThrows(IllegalStateException.class, () -> tiket.pesanKursi(21));
    }

    @Test
    @DisplayName("Exception 2: Buat tiket dengan harga 0 atau negatif")
    void testBuatTiketHargaTidakValid() {
        assertThrows(IllegalArgumentException.class, () ->
                new TiketKereta("KA-102", "Medan - Toba", 0, 15));
    }

    // --- PARAMETERIZED TEST ---

    @ParameterizedTest(name = "Pesan {0} kursi dari 20 -> sisa {1}")
    @CsvSource({
        "1, 19",
        "5, 15",
        "12, 8",
        "20, 0"
    })
    @DisplayName("Parameterized: Berbagai variasi jumlah pemesanan kursi")
    void testPesanKursiParameterized(int jumlahPesan, int ekspektasiSisa) {
        tiket.pesanKursi(jumlahPesan);
        assertEquals(ekspektasiSisa, tiket.getSisaKursi());
    }
}
