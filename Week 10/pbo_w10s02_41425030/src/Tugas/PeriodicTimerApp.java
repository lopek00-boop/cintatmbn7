/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas;

/**
 *
 * @author ASUS
 */
// Nama : Cinta Tambunan 
// NIM : 41425030 
// TUGAS NOMOR 2
import java.util.Timer;
import java.util.TimerTask;
import java.util.Date;

public class PeriodicTimerApp {
    public static void main(String[] args) {
        System.out.println("Program started");

        Timer timer = new Timer();

        TimerTask task = new TimerTask() {
            private int counter = 0;

            @Override
            public void run() {
                // Menampilkan waktu mulai
                System.out.println("Time started at:" + new Date());
                
                try {
                    // Simulasi proses tugas berjalan selama 5 detik
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Menampilkan waktu selesai setelah jeda 5 detik
                System.out.println("Time finished at:" + new Date());

                counter++;

                // Menghentikan program setelah mencetak 3 siklus sesuai contoh output
                if (counter >= 3) {
                    System.out.println("Program cancelled");
                    timer.cancel();
                    System.exit(0);
                }
            }
        };

        // Menjalankan tugas secara berulang setiap 5 detik menggunakan scheduleAtFixedRate
        timer.scheduleAtFixedRate(task, 0, 5000);
    }
}

/* Penjelasan Singkat mengenai Program yang saya bangun: 
Program ini untuk menampilkan tanggal dan waktu secara periodik 
menggunakan kelas Timer, TimerTask, dan objek Date. Saat pertama kali dijalankan, 
program mencetak teks "Program started". Selanjutnya, program memanfaatkan method timer.
scheduleAtFixedRate(task, 0, 5000) untuk menjalankan tugas secara berulang setiap interval 
waktu tertentu. Di dalam kelas TimerTask, baris pertama mencetak waktu saat tugas mulai 
dikerjakan menggunakan new Date() dengan format "Time started at:".lalu, program 
memberikan jeda (simulasi proses) selama 5 detik, kemudian mencetak waktu selesai dengan format "Time finished at:".
Counter juga disematkan di dalam program agar setelah mencapai 3 siklus penuh, timer akan dibatalkan menggunakan timer.
cancel() dan memunculkan teks "Program cancelled" sesuai dengan contoh output yang diminta.
*/