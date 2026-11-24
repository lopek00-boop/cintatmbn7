/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.praktikum.bank;

/**
 *
 * @author ASUS
 */


/*
public class RekeningBank {
        private int saldo; 
        
        public RekeningBank(int saldoAwal) {
             this.saldo = saldoAwal;
        }
        
        public void setor(int jumlah) { 
            int saldoSementara = this.saldo;
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            this.saldo = saldoSementara + jumlah;
        }
        
        public void tarik(int jumlah) {
            if(this.saldo >= jumlah) { 
                int saldoSementara = this.saldo;
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                this.saldo = saldoSementara - jumlah;
            }
        }
        
        public int getSaldo() {
                return saldo;
        }
}
*/ 
/*
public class RekeningBank {
    private int saldo;

    public RekeningBank(int saldoAwal) {
        this.saldo = saldoAwal;
    }

    public synchronized void setor(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus lebih dari 0");
        }
        int saldoSementara = this.saldo;
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.saldo = saldoSementara + jumlah;

        notifyAll();
    }

    public synchronized void tarikDenganTunggu(int jumlah) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }

        while (this.saldo < jumlah) {
            wait();
        }

        this.saldo -= jumlah;
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}
*/
public class RekeningBank {
    private int saldo;

    public RekeningBank(int saldoAwal) {
        this.saldo = saldoAwal;
    }

    public synchronized void setor(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus lebih dari 0");
        }
        int saldoSementara = this.saldo;
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.saldo = saldoSementara + jumlah;

        notifyAll();
    }

    public synchronized void tarikDenganTunggu(int jumlah) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }

        while (this.saldo < jumlah) {
            wait();
        }

        this.saldo -= jumlah;
    }

    // LATIHAN MANDIRI NO. 2: Tarik dengan timeout
    public synchronized boolean tarikDenganTunggu(int jumlah, long timeoutMillis) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }
        long waktuMulai = System.currentTimeMillis();
        long sisaWaktu = timeoutMillis;

        while (this.saldo < jumlah) {
            if (sisaWaktu <= 0) {
                return false; // Mengembalikan false jika timeout tercapai dan saldo belum cukup
            }
            wait(sisaWaktu);
            sisaWaktu = timeoutMillis - (System.currentTimeMillis() - waktuMulai);
        }

        this.saldo -= jumlah;
        return true; // Berhasil menarik dana
    }

    // LATIHAN MANDIRI NO. 1: Transfer antar rekening
    public void transfer(RekeningBank tujuan, int jumlah) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah transfer harus lebih dari 0");
        }

        // Mencegah deadlock dengan mengurutkan kunci berdasarkan hashCode objek
        RekeningBank lock1 = this;
        RekeningBank lock2 = tujuan;

        if (System.identityHashCode(this) > System.identityHashCode(tujuan)) {
            lock1 = tujuan;
            lock2 = this;
        }

        synchronized (lock1) {
            synchronized (lock2) {
                if (this.saldo < jumlah) {
                    throw new IllegalStateException("Saldo tidak mencukupi untuk transfer");
                }
                this.saldo -= jumlah;
                tujuan.setor(jumlah); // Memanggil method setor yang sudah thread-safe
            }
        }
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}

