# Praktikum PBO W12 S2 – Audit AI Code Generated (ToysRent)
**Nama:** Cinta Tambunan
**NIM:** 41425030
**Program Studi:** DIV Teknologi Rekayasa Perangkat Lunak (TRPL)

## Pendahuluan
Praktikum PBO W12 S2 membahas Audit AI Code Generated. Pada praktikum ini, dilakukan pembuatan dan pemeriksaan kode program berdasarkan kebutuhan sistem ToysRent, yaitu aplikasi persewaan mainan dan aksesoris anak-anak.

Pengerjaan praktikum dilakukan melalui 5 tahap audit, yaitu menulis kebutuhan (requirements), membaca draft kode, menjalankan dan melakukan debugging, menulis test JUnit, serta memperbaiki kode dan melakukan pengujian ulang.

Tujuan dari audit ini adalah untuk memastikan kode yang dibuat sesuai dengan kebutuhan sistem, dapat berjalan dengan baik, serta memiliki hasil yang sesuai dengan yang diharapkan.

## Alur 5 Tahap Audit AI Code Generated

### Tahap 1 – Tulis Kebutuhan (Requirements)

Mengidentifikasi kebutuhan sistem ToysRent berdasarkan soal praktikum, termasuk fitur, aturan, dan kasus batas yang harus diperhatikan sebelum membuat kode.

### Tahap 2 – Baca Draft Kode

Membaca dan memeriksa draft kode yang dibuat, kemudian mencocokkan setiap kebutuhan dengan class, attribute, dan method yang terdapat pada kode.

### Tahap 3 – Jalankan dan Debug

Menjalankan program untuk memeriksa apakah kode dapat berjalan dengan baik, mengamati output, serta memperbaiki error yang ditemukan.

### Tahap 4 – Tulis Test JUnit

Membuat test menggunakan JUnit untuk memeriksa method dan memastikan hasil program sesuai dengan kebutuhan serta hasil yang diharapkan.

### Tahap 5 – Perbaiki dan Uji Ulang

Memperbaiki kode berdasarkan hasil audit dan pengujian, kemudian menjalankan test ulang untuk memastikan perbaikan sudah sesuai.

---

# Tahap 1 – Tulis Kebutuhan (Requirements)

Pada tahap ini, kebutuhan sistem ToysRent diidentifikasi berdasarkan deskripsi soal praktikum. Kebutuhan tersebut meliputi data yang harus disimpan, fitur yang harus tersedia, aturan sistem, serta kasus batas yang perlu diperhatikan dalam implementasi.

## 1. Kebutuhan Pengguna

ToysRent memiliki dua jenis pengguna, yaitu Member dan Admin.

### Member

Member dapat:

- Menyewa barang.
- Menitipkan barang untuk disewakan.
- Melakukan pemesanan.
- Menyimpan beberapa alamat.
- Melihat riwayat chat.
- Memberikan review terhadap barang yang sedang atau pernah disewa.

Data pengguna yang perlu disimpan meliputi nama lengkap, alamat email, tanggal lahir, nomor KTP, nomor telepon, dan alamat.

### Admin

Admin bertugas:

- Memeriksa ketersediaan barang.
- Mengonfirmasi pemesanan.
- Menginformasikan barang yang belum tersedia kepada anggota.
- Membantu proses pemesanan dan penyewaan.

## 2. Kebutuhan Item dan Barang

Sistem membedakan Item dan Barang.

### Item

Item merupakan jenis atau model mainan yang disimpan dalam sistem. Data item meliputi:

- Nama item yang unik.
- Nama bahan.
- Rentang usia anak yang cocok.
- Deskripsi.
- Kategori.

### Barang

Barang merupakan unit fisik dari suatu item. Data barang meliputi:

- ID barang otomatis.
- Warna.
- Lama penggunaan.
- Kondisi.
- URL foto barang.

Satu item dapat memiliki beberapa barang fisik yang berbeda.

## 3. Kebutuhan Kategori

- Kategori memiliki nama dan level.
- Kategori dapat memiliki subkategori.
- Subkategori dapat memiliki subkategori lainnya.
- Setiap item harus tergolong ke tepat satu kategori.

## 4. Kebutuhan Membership

ToysRent memiliki tiga level keanggotaan:

- Bronze
- Silver
- Gold

Setiap level menyimpan nama level, minimum poin, dan deskripsi. Poin anggota dapat bertambah melalui aktivitas menyewa atau menitipkan barang. Batas minimum poin setiap level ditentukan oleh manajemen dan dapat diperbarui.

## 5. Kebutuhan Harga Sewa dan Royalti

Harga sewa dan persentase royalti setiap barang dibedakan berdasarkan level membership.

Contoh tarif dari soal:

| Level  | Royalti | Harga Sewa per Pekan |
| ------ | ------: | -------------------: |
| Bronze |      5% |             Rp20.000 |
| Silver |     10% |             Rp15.000 |
| Gold   |     15% |             Rp10.000 |

## 6. Kebutuhan Pemesanan (Order)

- Anggota harus melakukan pemesanan sebelum menyewa barang.
- Satu pemesanan dapat berisi beberapa barang.
- Setiap barang memiliki durasi sewa masing-masing.
- Tanggal mulai dan tanggal kembali barang dapat berbeda.
- Order memiliki ID otomatis.
- Sistem menyimpan tanggal dan waktu pemesanan.
- Sistem menyimpan kuantitas barang yang dipesan.
- Sistem menyimpan status order.
- Sistem menghitung nominal harga sewa dan ongkos pengiriman serta pengembalian.

## 7. Kebutuhan Pengiriman dan Pengembalian

- Satu order dapat memiliki beberapa pengiriman.
- Satu pengiriman hanya berasal dari satu order.
- Satu order dapat memiliki beberapa pengembalian.
- Satu pengembalian hanya berasal dari satu order.
- Metode pengiriman dapat berupa pengambilan di gudang atau pengiriman ke alamat.
- Metode pengembalian dapat berupa pengembalian ke gudang atau penjemputan barang.
- Setiap pengiriman dan pengembalian memiliki nomor resi unik.
- Sistem menyimpan metode, tanggal, dan ongkos.

## 8. Kebutuhan Chat

Sistem menyediakan fitur chat antara Member dan Admin. Data chat yang disimpan meliputi nama pengirim, konten pesan, serta tanggal dan waktu pesan.

## 9. Kebutuhan Alamat

- Member dapat menyimpan lebih dari satu alamat.
- Nama alamat unik untuk setiap anggota, misalnya Rumah, Kos, atau Kantor.
- Alamat menyimpan jalan, nomor rumah, kota, dan kode pos.
- Alamat dapat dipilih saat melakukan pemesanan.

## 10. Kebutuhan Review

- Review berisi deskripsi dan tanggal review.
- Hanya anggota yang sedang atau pernah menyewa barang yang dapat memberikan review terhadap barang tersebut.

## 11. Aturan dan Kasus Batas

Beberapa aturan dan kasus batas yang perlu diperhatikan:

| No. | Aturan                      | Kasus yang diperiksa                                        |
| --- | --------------------------- | ----------------------------------------------------------- |
| 1   | Nama item unik              | Nama item yang sama tidak boleh didaftarkan berulang        |
| 2   | Item memiliki satu kategori | Item tidak boleh tanpa kategori                             |
| 3   | Poin membership             | Poin nol, negatif, dan batas kenaikan level                 |
| 4   | Harga sewa                  | Harga nol, negatif, dan tarif berdasarkan level             |
| 5   | Royalti                     | Persentase di bawah 0% atau di atas 100%                    |
| 6   | Durasi sewa                 | Durasi nol, negatif, atau valid                             |
| 7   | Barang pesanan              | Barang tersedia atau tidak tersedia                         |
| 8   | Order                       | Order kosong atau berisi beberapa barang                    |
| 9   | Pengiriman                  | Beberapa batch pengiriman dari satu order                   |
| 10  | Pengembalian                | Pengembalian sebagian dan beberapa kali                     |
| 11  | Alamat                      | Nama alamat duplikat pada anggota yang sama                 |
| 12  | Review                      | Anggota yang belum pernah menyewa mencoba memberikan review |
| 13  | ID barang                   | ID barang tidak boleh duplikat                              |
| 14  | Status order                | Perubahan status sesuai proses pemesanan                    |
| 15  | Kategori                    | Kategori induk dan subkategori bertingkat                   |

Kasus batas tersebut digunakan sebagai acuan dalam pembuatan kode dan pengujian. Beberapa validasi tambahan, seperti penolakan poin negatif, durasi sewa minimal satu minggu, dan batas persentase royalti 0–100%, ditetapkan pada implementasi draft.

---

# Tahap 2 – Baca Draft Kode

Pada tahap ini, draft kode dibuat berdasarkan requirements ToysRent karena skeleton code tidak tersedia. Draft kemudian diperiksa dengan mencocokkan kebutuhan sistem terhadap class, attribute, method, serta relasi yang dibuat.

## 1. Class yang dibuat

| Class           | Fungsi                                                                    |
| --------------- | ------------------------------------------------------------------------- |
| User            | Abstract class untuk data umum pengguna                                   |
| Member          | Pengguna yang dapat menyewa, memiliki poin, alamat, dan memberikan review |
| Admin           | Pengguna yang dapat melakukan konfirmasi order                            |
| MembershipLevel | Menentukan level Bronze, Silver, dan Gold berdasarkan poin                |
| Address         | Menyimpan alamat anggota                                                  |
| Category        | Menyimpan kategori dan subkategori                                        |
| Item            | Menyimpan data jenis/model mainan                                         |
| PhysicalItem    | Menyimpan data unit barang fisik                                          |
| RentalRate      | Menyimpan tarif sewa dan persentase royalti                               |
| OrderStatus     | Menyimpan status order dalam enum                                         |
| OrderLine       | Menyimpan detail barang dalam order dan durasi sewa                       |
| RentalOrder     | Menyimpan data order dan menghitung total harga sewa                      |
| Shipment        | Menyimpan data batch pengiriman dan nomor resi                            |
| ReturnRecord    | Menyimpan data batch pengembalian dan nomor resi                          |
| ChatMessage     | Menyimpan data pesan chat                                                 |
| Review          | Menyimpan review anggota terhadap item                                    |
| Main            | Menjalankan simulasi fungsionalitas program                               |

## 2. Penerapan OOP

### Encapsulation

Atribut pada class dibuat menggunakan access modifier `private` dan diakses melalui method yang disediakan, seperti getter atau method untuk mengubah data tertentu.

### Inheritance

Class `Member` dan `Admin` mewarisi class `User`, sehingga keduanya memiliki data umum pengguna.

### Polymorphism

Method `getRole()` pada class `User` diimplementasikan berbeda oleh `Member` dan `Admin`. Objek keduanya dapat dipanggil melalui tipe `User`, tetapi menghasilkan role yang berbeda.

### Abstract Class

Class `User` dibuat sebagai abstract class karena digunakan sebagai dasar untuk class `Member` dan `Admin`.

## 3. Hasil Audit Draft

| Kebutuhan                                     | Hasil Pemeriksaan Draft                      |
| --------------------------------------------- | -------------------------------------------- |
| Data umum pengguna                            | Sebagian diterapkan                          |
| Member dan Admin                              | Sudah dibuat                                 |
| Inheritance                                   | Sudah diterapkan                             |
| Abstract class                                | Sudah diterapkan                             |
| Polymorphism                                  | Sudah diterapkan melalui `getRole()`         |
| Kategori bertingkat                           | Sudah diterapkan melalui relasi parent-child |
| Item dan barang fisik                         | Sudah dibedakan                              |
| ID barang otomatis                            | Sudah diterapkan                             |
| Membership berdasarkan poin                   | Sudah diterapkan                             |
| Harga sewa berdasarkan level                  | Sudah dibuat melalui RentalRate              |
| Order beberapa barang                         | Sudah diterapkan melalui OrderLine           |
| Total harga sewa                              | Sudah diterapkan                             |
| Pengiriman                                    | Sudah dibuat                                 |
| Pengembalian                                  | Sudah dibuat                                 |
| Chat                                          | Sudah dibuat                                 |
| Alamat member                                 | Sudah dibuat                                 |
| Review berdasarkan riwayat sewa               | Sudah diterapkan melalui pengecekan rental   |
| Keunikan nama item                            | Belum divalidasi secara global               |
| Tanggal mulai dan kembali per barang          | Belum diterapkan                             |
| Kuantitas barang pada order                   | Belum dikelola secara lengkap                |
| Status setiap barang pesanan                  | Belum dikelola secara lengkap                |
| Status master yang dapat diubah admin         | Belum diterapkan                             |
| Pengiriman/pengembalian untuk barang tertentu | Belum dikelola secara lengkap                |
| Penyimpanan database                          | Belum diterapkan                             |

## 4. Kesimpulan Audit Draft

Draft kode telah mencakup sebagian kebutuhan utama ToysRent dan menerapkan konsep OOP berupa encapsulation, inheritance, polymorphism, serta abstract class. Namun, masih terdapat beberapa kebutuhan yang belum diimplementasikan secara lengkap, terutama terkait pengelolaan ketersediaan barang, tanggal sewa per barang, kuantitas, status barang pesanan, dan pengelolaan data secara permanen.

---

# Tahap 3 – Jalankan dan Debug

Pada tahap ini, program dijalankan untuk memeriksa apakah kode dapat dikompilasi dan simulasi berjalan sesuai dengan yang diharapkan.

## 1. Langkah Menjalankan Program

1. Membuka project ToysRent di NetBeans.
2. Membuka class `Main.java`.
3. Menjalankan program.
4. Mengamati output pada bagian Output NetBeans.
5. Memeriksa apakah hasil simulasi sesuai dengan alur program.

## 2. Hasil Simulasi

Output simulasi yang diperoleh dari draft program:

```text
Cinta Tambunan - Member
Admin ToysRent - Admin
Level: Silver
Order #1 status CONFIRMED
Total sewa: Rp60000; ongkos: Rp5000
Resi: TR-S1; chat: Terima kasih!;
review: Barang baik dan sesuai.
```

## 3. Analisis Hasil

Berdasarkan output simulasi, program berhasil menjalankan beberapa fungsi, yaitu:

- Menampilkan role Member dan Admin.
- Menentukan level membership berdasarkan poin.
- Membuat order dan mengubah status order melalui konfirmasi Admin.
- Menghitung total harga sewa.
- Menambahkan ongkos pengiriman.
- Membuat nomor resi pengiriman.
- Membuat pesan chat.
- Membuat review setelah riwayat sewa dicatat.

## 4. Hasil Debugging

Hasil menjalankan simulasi draft menunjukkan bahwa kode dapat dikompilasi dan fungsi yang dipanggil pada Main dapat berjalan.

**Hasil verifikasi pada NetBeans:**

- Status program: (isi setelah menjalankan di NetBeans)
- Error yang ditemukan: (isi jika ada)
- Perbaikan yang dilakukan: (isi jika ada)
- Bukti: Screenshot Output NetBeans.

---

# Tahap 4 – Tulis Test JUnit

Pada tahap ini, test dibuat menggunakan JUnit untuk memeriksa beberapa method dan aturan penting dalam program ToysRent.

Test dibuat untuk memastikan hasil aktual sesuai dengan hasil yang diharapkan, termasuk memeriksa kondisi valid dan kondisi yang seharusnya ditolak.

## 1. Test Case

| No. | Nama Test                                | Tujuan Pengujian                                     | Hasil yang Diharapkan                                               |
| --- | ---------------------------------------- | ---------------------------------------------------- | ------------------------------------------------------------------- |
| 1   | `poinMenentukanLevelMembership`          | Memeriksa perubahan level berdasarkan poin           | Poin 99 berada pada Bronze, setelah ditambah 1 menjadi Silver       |
| 2   | `durasiSewaMenghitungTotal`              | Memeriksa perhitungan harga sewa dan validasi durasi | 4 minggu menghasilkan Rp80.000 dan durasi 0 ditolak                 |
| 3   | `orderMenghitungTotalDariBeberapaBarang` | Memeriksa total harga beberapa detail order          | Total sewa menjadi Rp50.000                                         |
| 4   | `memberTidakBisaReviewItemBelumDisewa`   | Memeriksa aturan review berdasarkan riwayat sewa     | Review ditolak sebelum menyewa dan berhasil setelah riwayat dicatat |
| 5   | `namaAlamatMemberTidakBolehDuplikat`     | Memeriksa nama alamat yang sama                      | Nama alamat duplikat ditolak                                        |

## 2. Hasil Pengujian JUnit

Hasil test perlu diperiksa melalui NetBeans setelah menjalankan file `ToysRentTest.java`.

- Jumlah test: (isi sesuai hasil aktual)
- Test berhasil: (isi sesuai hasil aktual)
- Test gagal: (isi sesuai hasil aktual)
- Error: (isi jika ada)
- Bukti: Screenshot hasil pengujian JUnit.

## 3. Analisis Pengujian

Pengujian dilakukan untuk memeriksa validasi poin membership, perhitungan harga sewa, perhitungan total order, aturan pemberian review, serta keunikan nama alamat anggota.

Jika terdapat test yang gagal, hasil tersebut digunakan sebagai acuan untuk mencari bagian kode yang perlu diperbaiki pada tahap berikutnya.

---

# Tahap 5 – Perbaiki dan Uji Ulang

Pada tahap ini, kode diperbaiki berdasarkan hasil audit draft, hasil menjalankan program, dan hasil pengujian JUnit.

## 1. Perbaikan yang Diterapkan pada Draft

Beberapa validasi dan perbaikan yang sudah dimasukkan ke draft:

- Poin anggota tidak boleh negatif.
- Penambahan poin tidak boleh bernilai negatif.
- Level membership diperbarui ketika poin bertambah.
- Durasi sewa harus minimal satu minggu.
- Harga sewa tidak boleh negatif.
- Persentase royalti dibatasi antara 0% sampai 100%.
- Item harus memiliki kategori.
- Rentang usia item harus valid.
- Barang fisik harus memiliki item.
- Lama penggunaan barang tidak boleh negatif.
- Order harus memiliki Member.
- Detail order harus valid.
- Ongkos tidak boleh negatif.
- Nama alamat yang sama pada Member ditolak.
- Review hanya dapat diberikan jika anggota memiliki riwayat sewa item tersebut.

## 2. Pengujian Ulang

Setelah perbaikan diterapkan, test JUnit dijalankan kembali untuk memeriksa fungsi-fungsi yang diperbaiki.

Hasil pengujian ulang:

- Jumlah test: (isi hasil aktual)
- Berhasil: (isi hasil aktual)
- Gagal: (isi hasil aktual)
- Perbaikan tambahan: (isi jika ada)
- Bukti: Screenshot hasil pengujian ulang.

## 3. Kesimpulan Tahap 5

Perbaikan dilakukan untuk meningkatkan kesesuaian kode dengan kebutuhan ToysRent. Pengujian ulang digunakan untuk memastikan validasi dan perhitungan yang diperbaiki menghasilkan hasil sesuai dengan yang diharapkan.

---

# Kesimpulan Praktikum

Berdasarkan praktikum Audit AI Code Generated, pembuatan kode tidak cukup hanya dengan menghasilkan program, tetapi perlu dilakukan pemeriksaan terhadap kebutuhan sistem, pembacaan draft kode, menjalankan program, membuat test, serta melakukan perbaikan dan pengujian ulang.

Melalui praktikum ini, kebutuhan sistem ToysRent digunakan sebagai acuan untuk memeriksa kode. Draft program juga menerapkan konsep Pemrograman Berorientasi Objek, seperti encapsulation, inheritance, polymorphism, dan abstract class.

Audit menunjukkan bahwa draft telah mencakup beberapa fungsi dasar ToysRent, tetapi masih memiliki kebutuhan yang belum sepenuhnya diimplementasikan. Oleh karena itu, hasil audit dan test digunakan untuk mengetahui bagian yang perlu dikembangkan lebih lanjut agar program semakin sesuai dengan kebutuhan sistem.

---

## Catatan Pengembangan

Draft program masih berupa simulasi dan belum sepenuhnya mencakup seluruh kebutuhan ToysRent. Beberapa fitur yang masih perlu dikembangkan antara lain:

- Penyimpanan data ke database.
- Validasi keunikan nama item secara keseluruhan.
- Pengelolaan tanggal mulai dan tanggal kembali setiap barang.
- Pengelolaan kuantitas barang dalam order.
- Pengelolaan status setiap barang pesanan.
- Pengelolaan status master oleh Admin.
- Pengelolaan ketersediaan barang.
- Pengiriman dan pengembalian bertahap untuk barang tertentu.
- Data pengguna yang lebih lengkap sesuai requirements.

Pengembangan tersebut dapat dilakukan untuk meningkatkan kelengkapan dan kesesuaian program terhadap seluruh requirements ToysRent.