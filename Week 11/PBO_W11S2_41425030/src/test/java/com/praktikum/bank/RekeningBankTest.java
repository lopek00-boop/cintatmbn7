/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.praktikum.bank;

import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

/**
 *
 * @author ASUS
 */

public class RekeningBankTest {
    
    private RekeningBank rekening;
    
    @BeforeEach
    void setUp() {
        rekening = new RekeningBank(0);
    }
    
    @Test
    @DisplayName("Skenario 1: Transaksi setor dan tarik normal secara sekuensial")
    void testTransaksiNormal() throws InterruptedException {
        rekening.setor(50000);
        rekening.tarikDenganTunggu(20000);
        assertEquals(30000, rekening.getSaldo(), "Saldo akhir harus tepat 30000");
    }

    @Test
    @DisplayName("Skenario 2: Input nominal negatif atau nol harus melempar Exception")
    void testInputTidakValid() {
        assertThrows(IllegalArgumentException.class, () -> {
            rekening.setor(-5000);
        }, "Setor negatif harus ditolak dengan IllegalArgumentException");
    }

    @Test
    @DisplayName("Skenario 3: Bebas Race Condition pada eksekusi 100 Thread bersamaan")
    void testConcurrencySetor() throws InterruptedException {
        int jumlahThread = 100;
        int nominalSetor = 1000;
        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(jumlahThread);

        for (int i = 0; i < jumlahThread; i++) {
            executor.submit(() -> {
                try {
                    rekening.setor(nominalSetor);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        assertEquals(100000, rekening.getSaldo(),
            "Saldo harus tepat 100000 tanpa kehilangan data akibat race condition");
    }

    @Test
    @DisplayName("Skenario 4: Koordinasi Thread menggunakan wait() dan notifyAll()")
    void testWaitNotifyTarikTunggu() {
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> {
            Thread threadPenarik = new Thread(() -> {
                try {
                    rekening.tarikDenganTunggu(50000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            Thread threadPenyetor = new Thread(() -> {
                try {
                    Thread.sleep(200);
                    rekening.setor(70000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            threadPenarik.start();
            threadPenyetor.start();

            threadPenarik.join();
            threadPenyetor.join();

            assertEquals(20000, rekening.getSaldo(),
                "Thread penarik harus menunggu penyetor, lalu saldo tersisa 20000");
        });
    }
    // LATIHAN MANDIRI NO. 3

    @Test
    @DisplayName("Skenario 5: Latihan Mandiri - Pengujian Transfer Paralel Antar Rekening")
    void testTransferParalel() throws InterruptedException {
        RekeningBank rekeningAsal = new RekeningBank(100000);
        RekeningBank rekeningTujuan = new RekeningBank(50000);

        ExecutorService executor = Executors.newFixedThreadPool(10);
        int jumlahTask = 50;
        CountDownLatch latch = new CountDownLatch(jumlahTask);

        for (int i = 0; i < jumlahTask; i++) {
            executor.submit(() -> {
                try {
                    rekeningAsal.transfer(rekeningTujuan, 1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        assertEquals(50000, rekeningAsal.getSaldo(), "Saldo rekening asal harus sisa 50000");
        assertEquals(100000, rekeningTujuan.getSaldo(), "Saldo rekening tujuan harus bertambah jadi 100000");
        assertEquals(150000, rekeningAsal.getSaldo() + rekeningTujuan.getSaldo(), 
            "Total keseluruhan saldo kedua rekening harus tetap konsisten (150000)");
    }

    @Test
    @DisplayName("Skenario 6: Latihan Mandiri - Pengujian Timeout Penarikan Dana")
    void testTarikDenganTimeout() throws InterruptedException {
        boolean hasilBerhasil = rekening.tarikDenganTunggu(50000, 300);

        assertFalse(hasilBerhasil, "Penarikan harus gagal/timeout karena penyetor tidak datang");
        assertEquals(0, rekening.getSaldo(), "Saldo harus tetap 0 karena penarikan dibatalkan");
    }
}
