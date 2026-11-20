/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas;

/**
 *
 * @author ASUS
 */

// Nama: Cinta Tambunan 
// NIM : 41425030 
// TUGAS NOMOR 1 
import java.util.Timer;
import java.util.TimerTask;

public class ReminderApp {
    public static void main(String[] args) {
        // Membuat objek Timer(membuat timer baru buat mengatur waktu dilatar belakangnya 
        Timer timer = new Timer();

        // Menampilkan output pertama secara langsung
        System.out.println("Task scheduled.");

        // Membuat tugas (TimerTask) untuk memunculkan "time's up!" setelah 15 detik
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                System.out.println("time's up!");
                // Menghentikan timer setelah tugas selesai dieksekusi
                timer.cancel();
            }
        };

        // Menjadwalkan task untuk berjalan setelah delay 15000 milidetik (15 detik), Tanpa menggunakan Thread.sleep() di method main
        timer.schedule(task, 15000);
    }
}

/* PENJELASAN SINGKAT MENGENAI PROGRAM YANG SAYA BANGUN INI YAITU: 
Program reminder waktu ini dibuat menggunakan kelas Timer dan TimerTask untuk menjadwalkan tugas di latar belakang tanpa membuat program menjadi freeze/macet. 
Saat program dijalankan, baris pertama langsung mencetak teks "Task scheduled.". Selanjutnya, program menggunakan perintah timer.schedule(task, 15000) untuk menunggu selama 
15 detik secara asinkron. Begitu durasi 15 detik tersebut habis, sistem otomatis menjalankan method di dalam TimerTask untuk memunculkan teks "time's up!". Terakhir, perintah timer.
cancel() dipanggil untuk mematikan timer sehingga program dapat berhenti dengan bersih.
*/