# Praktikum PBO W12 S2 – Audit AI Code Generated (ToysRent)
Nama: Cinta Tambunan  
NIM: 41425030  
Program Studi:DIV Teknologi Rekayasa Perangkat Lunak 

## Alur 5 Tahap Audit AI Code Generated

Praktikum ini dilakukan untuk memeriksa kode program ToysRent yang dibuat dengan bantuan AI. Proses audit dilakukan melalui lima tahap, mulai dari memahami kebutuhan sistem sampai memperbaiki dan menguji ulang kode.
1. **Tahap 1 – Tulis Kebutuhan (Requirements)**  
   Mengidentifikasi kebutuhan sistem ToysRent berdasarkan soal praktikum. Kebutuhan yang dicatat meliputi fitur, data, aturan, dan kondisi yang perlu diperhatikan dalam program.

2. **Tahap 2 – Baca Draft Kode**  
   Membaca dan memeriksa kode yang sudah dibuat. Setiap class, attribute, dan method dicocokkan dengan kebutuhan sistem untuk mengetahui bagian yang sudah sesuai dan yang masih perlu diperbaiki.

3. **Tahap 3 – Jalankan dan Debug**  
   Menjalankan program melalui NetBeans untuk melihat apakah kode dapat dikompilasi dan berjalan dengan baik. Jika ditemukan error, dilakukan pemeriksaan dan perbaikan pada bagian yang bermasalah.

4. **Tahap 4 – Tulis Test JUnit**  
   Membuat pengujian menggunakan JUnit untuk memeriksa beberapa method dan aturan dalam sistem. Pengujian dilakukan dengan membandingkan hasil program dengan hasil yang diharapkan.

5. **Tahap 5 – Perbaiki dan Uji Ulang**  
   Memperbaiki kode berdasarkan hasil pemeriksaan dan pengujian. Setelah itu, test dijalankan kembali untuk memastikan perbaikan sudah berjalan sesuai kebutuhan.
----------------------------------------------------------------------------------------------------------------------------------------
# Tahap 1 – Tulis Kebutuhan (Requirements)
Pada tahap pertama, saya mengidentifikasi kebutuhan sistem ToysRent berdasarkan soal praktikum. Tujuannya agar sebelum membuat kode, saya sudah mengetahui fitur apa saja yang dibutuhkan dan aturan apa yang harus diperhatikan.

## 1. Kebutuhan Pengguna
ToysRent memiliki dua jenis pengguna, yaitu Member dan Admin.
* Member
Member dapat melakukan beberapa aktivitas, seperti:
- Menyewa barang.
- Menitipkan barang untuk disewakan.
- Melakukan pemesanan.
- Menyimpan lebih dari satu alamat.
- Melihat riwayat percakapan dengan Admin.
- Memberikan review terhadap barang yang pernah disewa.
Data Member yang perlu disimpan meliputi nama lengkap, email, tanggal lahir, nomor KTP, nomor telepon, dan alamat.

* Admin
Admin bertugas membantu proses penyewaan dan pengelolaan pesanan, seperti:
- Memeriksa ketersediaan barang.
- Mengonfirmasi pemesanan.
- Memberikan informasi jika barang belum tersedia.
- Membantu proses pemesanan dan penyewaan.

## 2. Kebutuhan Item dan Barang
Dalam sistem ToysRent, Item dan Barang memiliki fungsi yang berbeda.
Item merupakan jenis atau model mainan yang terdaftar di sistem. Data yang dibutuhkan meliputi:
- Nama item yang unik.
- Nama bahan.
- Rentang usia anak yang sesuai.
- Deskripsi.
- Kategori.

Barang merupakan unit fisik dari suatu item. Data yang dibutuhkan meliputi:
- ID barang otomatis.
- Warna.
- Lama penggunaan.
- Kondisi barang.
- URL foto barang.
Satu Item dapat memiliki beberapa Barang fisik dengan kondisi atau warna yang berbeda.

## 3. Kebutuhan Kategori
- Kategori memiliki nama dan level.
- Kategori dapat memiliki subkategori.
- Subkategori dapat memiliki subkategori lainnya.
- Setiap item harus masuk ke satu kategori.

## 4. Kebutuhan Membership
ToysRent memiliki tiga level membership, yaitu:
- Bronze
- Silver
- Gold
Setiap level memiliki nama, minimum poin, dan deskripsi. Poin anggota dapat bertambah melalui aktivitas menyewa atau menitipkan barang.
Batas minimum poin untuk setiap level ditentukan oleh manajemen dan dapat diperbarui.

## 5. Kebutuhan Harga Sewa dan Royalti
Harga sewa dan persentase royalti dibedakan berdasarkan level membership.
tarif berdasarkan modul praktikum:
| Level | Royalti | Harga Sewa per Pekan |
| Bronze | 5% | Rp20.000 |
| Silver | 10% | Rp15.000 |
| Gold | 15% | Rp10.000 |

## 6. Kebutuhan Pemesanan (Order)
- Member harus melakukan pemesanan sebelum menyewa barang.
- Satu order dapat berisi beberapa barang.
- Setiap barang memiliki durasi sewa masing-masing.
- Tanggal mulai dan tanggal pengembalian dapat berbeda.
- Order memiliki ID otomatis.
- Sistem menyimpan tanggal dan waktu pemesanan.
- Sistem menyimpan jumlah barang yang dipesan.
- Sistem menyimpan status order.
- Sistem menghitung harga sewa serta ongkos pengiriman dan pengembalian.

## 7. Kebutuhan Pengiriman dan Pengembalian
- Satu order dapat memiliki beberapa pengiriman.
- Satu pengiriman hanya berasal dari satu order.
- Satu order dapat memiliki beberapa pengembalian.
- Satu pengembalian hanya berasal dari satu order.
- Pengiriman dapat dilakukan melalui pengambilan di gudang atau dikirim ke alamat.
- Pengembalian dapat dilakukan ke gudang atau melalui penjemputan.
- Setiap pengiriman dan pengembalian memiliki nomor resi unik.
- Sistem menyimpan metode, tanggal, dan ongkos.

## 8. Kebutuhan Chat
Sistem menyediakan fitur chat antara Member dan Admin. Informasi yang disimpan meliputi pengirim, isi pesan, serta tanggal dan waktu pesan dikirim.

## 9. Kebutuhan Alamat
- Member dapat menyimpan beberapa alamat.
- Nama alamat harus unik untuk setiap Member.
- Contohnya Rumah, Kos, atau Kantor.
- Alamat menyimpan informasi jalan, nomor rumah, kota, dan kode pos.
- Alamat dapat dipilih saat melakukan pemesanan.

## 10. Kebutuhan Review
- Review berisi deskripsi dan tanggal pemberian review.
- Member hanya dapat memberikan review terhadap barang yang sedang atau pernah disewanya.

## 11. Aturan dan Kasus Batas
Selain fitur utama, ada beberapa kondisi yang perlu diperhatikan agar program tidak menerima data yang salah.
| No. | Aturan | Kondisi yang Diperiksa |
| 1 | Nama item harus unik | Nama item yang sama didaftarkan kembali |
| 2 | Item harus memiliki kategori | Item dibuat tanpa kategori |
| 3 | Poin membership | Poin nol, negatif, dan batas kenaikan level |
| 4 | Harga sewa | Harga nol atau negatif |
| 5 | Royalti | Persentase kurang dari 0% atau lebih dari 100% |
| 6 | Durasi sewa | Durasi nol, negatif, atau valid |
| 7 | Ketersediaan barang | Barang tersedia atau tidak tersedia |
| 8 | Order | Order kosong atau memiliki beberapa barang |
| 9 | Pengiriman | Beberapa pengiriman dari satu order |
| 10 | Pengembalian | Pengembalian sebagian atau beberapa kali |
| 11 | Alamat | Nama alamat yang sama pada satu Member |
| 12 | Review | Member yang belum pernah menyewa memberikan review |
| 13 | ID barang | ID barang yang sama digunakan kembali |
| 14 | Status order | Perubahan status sesuai proses pemesanan |
| 15 | Kategori | Kategori induk dan subkategori bertingkat |
Daftar ini digunakan sebagai acuan saat membuat dan memeriksa kode. Beberapa aturan tambahan, seperti durasi sewa minimal satu minggu dan royalti antara 0% sampai 100%, juga digunakan sebagai validasi pada draft program.
-----------------------------------------------------------------------------------------------------------------------------------------

# Tahap 2 – Baca Draft Kode
Setelah kebutuhan sistem dicatat, tahap berikutnya adalah membaca dan memeriksa draft kode ToysRent.
Draft kode dibuat berdasarkan requirements karena skeleton code tidak tersedia. Setiap class diperiksa untuk mengetahui apakah fungsi yang dibuat sudah sesuai dengan kebutuhan sistem.

## 1. Class yang Dibuat
Berikut class dan enum yang digunakan dalam project ToysRent:
| Class | Fungsi |
| User | Menjadi abstract class untuk data umum pengguna |
| Member | Menyimpan data dan aktivitas anggota |
| Admin | Menyimpan data Admin dan aktivitas konfirmasi order |
| MembershipLevel | Menentukan level membership Bronze, Silver, dan Gold |
| Address | Menyimpan informasi alamat |
| Category | Mengelola kategori dan subkategori |
| Item | Menyimpan informasi item mainan |
| PhysicalItem | Menyimpan informasi barang fisik |
| RentalRate | Menyimpan tarif penyewaan |
| OrderStatus | Menyimpan status order menggunakan enum |
| OrderLine | Menyimpan detail barang dalam order |
| RentalOrder | Mengelola pesanan dan menghitung total sewa |
| Shipment | Menyimpan informasi pengiriman |
| ReturnRecord | Menyimpan informasi pengembalian |
| ChatMessage | Menyimpan pesan antara Member dan Admin |
| Review | Menyimpan review dari Member |
| Main | Menjalankan simulasi program |
| RentalException | Menangani kesalahan dalam proses penyewaan |
| FileStorage | Menyimpan dan membaca data menggunakan I/O Stream |
| RentalNotificationThread | Menjalankan notifikasi menggunakan multithreading |

## 2. Penerapan Konsep OOP
### Encapsulation
Encapsulation diterapkan dengan menggunakan access modifier `private` pada atribut tertentu. Data kemudian diakses atau diubah melalui getter, setter, maupun method yang disediakan oleh class.

### Inheritance
Inheritance diterapkan melalui class `Member` dan `Admin` yang mewarisi class `User`. Dengan cara ini, keduanya dapat menggunakan atribut dan method umum dari class induk.

### Polymorphism
Polymorphism diterapkan melalui penggunaan method yang memiliki implementasi berbeda pada class turunannya. Contohnya adalah method `getRole()` yang dapat menghasilkan role Member atau Admin.

### Abstract Class
Class `User` dibuat sebagai abstract class karena digunakan sebagai dasar untuk class Member dan Admin, bukan untuk membuat objek User secara langsung.

## 3. Hasil Audit Draft
Setelah membaca kode, saya mencocokkan kebutuhan sistem dengan class dan method yang sudah dibuat.
| Kebutuhan | Hasil Pemeriksaan |
| Data umum pengguna | Sebagian diterapkan |
| Member dan Admin | Sudah dibuat |
| Inheritance | Sudah diterapkan |
| Abstract class | Sudah diterapkan |
| Polymorphism | Sudah diterapkan |
| Encapsulation | Diterapkan melalui atribut dan method |
| Kategori bertingkat | Sudah dibuat |
| Item dan barang fisik | Sudah dibedakan |
| ID barang otomatis | Sudah dibuat |
| Membership berdasarkan poin | Sudah dibuat |
| Harga sewa berdasarkan level | Sudah dibuat melalui RentalRate |
| Order beberapa barang | Sudah dibuat melalui OrderLine |
| Perhitungan total sewa | Sudah diterapkan |
| Pengiriman | Sudah dibuat |
| Pengembalian | Sudah dibuat |
| Chat | Sudah dibuat |
| Alamat Member | Sudah dibuat |
| Review berdasarkan riwayat sewa | Sudah dibuat |
| Keunikan nama item secara global | Belum diterapkan secara lengkap |
| Tanggal mulai dan kembali setiap barang | Belum diterapkan secara lengkap |
| Kuantitas barang dalam order | Masih perlu dikembangkan |
| Status setiap barang pesanan | Belum diterapkan secara lengkap |
| Pengelolaan status oleh Admin | Belum diterapkan secara lengkap |
| Pengiriman dan pengembalian per barang | Belum diterapkan secara lengkap |
| Penyimpanan database | Belum diterapkan |

## 4. Kesimpulan Tahap 2
Dari pemeriksaan draft, sebagian besar class utama ToysRent sudah dibuat dan konsep OOP sudah diterapkan.
Namun, masih ada beberapa kebutuhan yang belum sepenuhnya terpenuhi, terutama pengelolaan ketersediaan barang, tanggal sewa, status setiap barang, dan penyimpanan data secara permanen.
Hasil pemeriksaan ini menjadi acuan untuk menjalankan program dan melakukan pengujian pada tahap selanjutnya.
-----------------------------------------------------------------------------------------------------------------------------------------
# Tahap 3 – Jalankan dan Debug
Pada tahap ketiga, program dijalankan melalui NetBeans untuk memeriksa apakah kode dapat dikompilasi dan fungsi-fungsi yang dibuat berjalan sesuai dengan alur program.

## 1. Langkah Menjalankan Program
Langkah yang dilakukan adalah:
1. Membuka project `PBO_W12S3_41425030` di NetBeans.
2. Membuka class `Main.java`.
3. Memilih Clean and Build untuk memeriksa kompilasi.
4. Menjalankan program menggunakan Run.
5. Memeriksa hasil program pada jendela Output NetBeans.

## 2. Hasil Menjalankan Program
Setelah dilakukan perbaikan, program berhasil dijalankan. Output menampilkan informasi Member, Admin, mainan, order, pengiriman, pengembalian, chat, dan review.
Selain itu, program juga berhasil menjalankan fitur Exception Handling, I/O Stream, dan Multithreading.
Beberapa hasil yang diperoleh:
- Member Cinta Tambunan berhasil melakukan penyewaan.
- Stok LEGO berkurang dari 10 menjadi 8 karena menyewa sebanyak 2 unit.
- Member dengan level GOLD mendapatkan diskon sebesar 15%.
- Total harga sewa sebelum diskon sebesar Rp90.000.
- Total setelah diskon menjadi Rp76.500.
- Status order berhasil berubah menjadi CONFIRMED.
- Informasi pengiriman dan pengembalian berhasil ditampilkan.
- Chat dan review berhasil ditampilkan.

## 3. Pengujian I/O Stream
Pada bagian I/O Stream, program berhasil menyimpan informasi order ke file `toysrent_data.txt`, kemudian membaca kembali data tersebut.
Output:
```text
--- I/O STREAM ---
Data berhasil disimpan ke file.

Data yang tersimpan:
Order ID: ORD001 | Member: Cinta Tambunan | Total: Rp 76500.0
```
Hasil tersebut menunjukkan bahwa proses penulisan dan pembacaan file sudah berjalan.

## 4. Pengujian Multithreading

Pada bagian Multithreading, program menjalankan dua thread untuk mengirimkan notifikasi kepada Member dan Admin.
Output:

```text
--- MULTITHREADING ---
Thread-0 : Notifikasi kepada member: pesanan telah dikonfirmasi.
Thread-1 : Notifikasi kepada admin: pesanan baru diterima.
Semua notifikasi selesai diproses.
```
Kedua notifikasi berhasil dijalankan menggunakan thread yang berbeda.

## 5. Hasil Debugging
Pada proses menjalankan program, sempat ditemukan beberapa error, terutama pada bagian Exception Handling, I/O Stream, dan Multithreading.

Perbaikan yang dilakukan:
| No. | Error atau Masalah | Perbaikan |
| 1 | RentalException belum mewarisi Exception | Mengubah RentalException agar extends Exception |
| 2 | Method saveData() tidak ditemukan | Menambahkan method saveData() pada FileStorage |
| 3 | Method readData() tidak ditemukan | Menambahkan method readData() pada FileStorage |
| 4 | IOException tidak dikenali | Menambahkan import java.io.IOException |
| 5 | RentalNotificationThread tidak ditemukan saat dijalankan | Memperbaiki class agar extends Thread dan menyediakan method run() |
Setelah perbaikan dilakukan, program berhasil dijalankan kembali tanpa runtime error.

**Hasil verifikasi NetBeans:**
- Status: BUILD SUCCESSFUL
- Runtime: Berhasil
- Exception Handling: Berhasil dijalankan pada proses penyewaan yang valid
- I/O Stream: Berhasil
- Multithreading: Berhasil
---------------------------------------------------------

# Tahap 4 – Tulis Test JUnit
Pada tahap keempat, pengujian dibuat menggunakan JUnit untuk memeriksa beberapa method dan aturan penting dalam sistem ToysRent.
Pengujian ini bertujuan untuk mengetahui apakah hasil program sudah sesuai dengan kebutuhan, baik ketika menerima data yang valid maupun ketika menerima data yang tidak sesuai aturan.

## 1. Test Case
| No. | Nama Test | Tujuan Pengujian | Hasil yang Diharapkan |
| 1 | `poinMenentukanLevelMembership` | Memeriksa perubahan level berdasarkan poin | Poin 99 berada pada Bronze dan setelah ditambah 1 menjadi Silver |
| 2 | `durasiSewaMenghitungTotal` | Memeriksa perhitungan harga dan validasi durasi | 4 minggu menghasilkan Rp80.000 dan durasi 0 ditolak |
| 3 | `orderMenghitungTotalDariBeberapaBarang` | Memeriksa total harga beberapa detail order | Total sewa menjadi Rp50.000 |
| 4 | `memberTidakBisaReviewItemBelumDisewa` | Memeriksa aturan pemberian review | Review ditolak sebelum menyewa dan berhasil setelah riwayat sewa dicatat |
| 5 | `namaAlamatMemberTidakBolehDuplikat` | Memeriksa keunikan nama alamat | Nama alamat duplikat ditolak |

## 2. Hasil Pengujian JUnit
Pengujian dilakukan melalui file `ToysRentTest.java` menggunakan JUnit.
Hasil pengujian diisi berdasarkan hasil aktual yang muncul di NetBeans.
- Jumlah test: 5
- Test berhasil: 5
- Test gagal: 0
- Error:0

## 3. Analisis Pengujian
Pengujian difokuskan pada beberapa bagian yang memiliki aturan khusus, seperti poin membership, perhitungan harga sewa, total order, pemberian review, dan pengelolaan alamat.
Dari pengujian tersebut dapat diketahui apakah method yang dibuat sudah memberikan hasil sesuai harapan. Jika terdapat test yang gagal, bagian tersebut perlu diperiksa kembali sebelum melanjutkan ke tahap perbaikan.

----------------------------------------------------------

# Tahap 5 – Perbaiki dan Uji Ulang
Pada tahap terakhir, perbaikan dilakukan berdasarkan hasil audit dan error yang ditemukan ketika program dijalankan.
Tujuannya agar kode tidak hanya berhasil dikompilasi, tetapi juga dapat menjalankan fungsi sesuai kebutuhan.

## 1. Perbaikan yang Dilakukan
Beberapa perbaikan yang sudah diterapkan pada draft program meliputi:
- Menambahkan validasi agar poin Member tidak bernilai negatif.
- Memastikan penambahan poin tidak menerima nilai negatif.
- Memperbarui level membership berdasarkan jumlah poin.
- Memastikan durasi sewa minimal satu minggu.
- Menolak harga sewa yang bernilai negatif.
- Membatasi persentase royalti antara 0% sampai 100%.
- Memastikan Item memiliki kategori.
- Memvalidasi rentang usia Item.
- Memastikan Barang fisik memiliki Item.
- Memastikan lama penggunaan barang tidak bernilai negatif.
- Memastikan Order memiliki Member.
- Memeriksa detail Order sebelum ditambahkan.
- Menolak ongkos pengiriman yang bernilai negatif.
- Menolak nama alamat yang sama pada Member.
- Memeriksa riwayat sewa sebelum Member memberikan review.
- Memperbaiki Custom Exception pada RentalException.
- Menambahkan method penyimpanan dan pembacaan file pada FileStorage.
- Memperbaiki RentalNotificationThread agar dapat menjalankan multithreading.

## 2. Hasil Menjalankan Ulang Program
Setelah perbaikan dilakukan, program dijalankan kembali melalui NetBeans.Hasil yang diperoleh menunjukkan bahwa:
- Program berhasil dikompilasi.
- Proses penyewaan berhasil dilakukan.
- Perhitungan total harga dan diskon berjalan.
- Data pesanan berhasil disimpan dan dibaca kembali.
- Dua thread notifikasi berhasil dijalankan.
- Program berakhir dengan pesan `TOYS RENT SYSTEM COMPLETED`.

**Hasil verifikasi:**
```text
--- MULTITHREADING ---
Thread-0 : Notifikasi kepada member: pesanan telah dikonfirmasi.
Thread-1 : Notifikasi kepada admin: pesanan baru diterima.
Semua notifikasi selesai diproses.

==========================================
        TOYS RENT SYSTEM COMPLETED
==========================================

BUILD SUCCESSFUL
```

## 3. Hasil Pengujian Ulang JUnit

Bagian ini diisi setelah seluruh test JUnit dijalankan kembali.
- Jumlah test: 5
- Test berhasil: 5
- Test gagal: 0
- Perbaikan tambahan: Tidak ada error yang ditemukan pada lima pengujian tersebut.

================================
       TOYS RENT TEST
================================
Test 1: Membership Discount - PASSED
Test 2: Rental Price - PASSED
Test 3: Item Stock - PASSED
Test 4: Order Status - PASSED
Test 5: Review Rating - PASSED

================================
           TEST RESULT
================================
Passed : 5
Failed : 0
Total  : 5
================================
BUILD SUCCESSFUL (total time: 0 seconds)

## 4. Kesimpulan Tahap 5

Dari proses perbaikan dan menjalankan ulang program, beberapa masalah yang ditemukan sebelumnya berhasil diperbaiki. Fitur utama yang diuji melalui Main.java sudah dapat berjalan, termasuk penyewaan, penyimpanan file, dan pengiriman notifikasi menggunakan multithreading.
Pengujian JUnit tetap diperlukan untuk memastikan setiap method dan validasi menghasilkan keluaran yang sesuai dengan kebutuhan.

----------------------------------------------------------
# Kesimpulan Praktikum
Melalui praktikum Audit AI Code Generated, saya belajar bahwa membuat kode dengan bantuan AI tidak berarti kode tersebut langsung benar dan bisa digunakan tanpa pemeriksaan.
Kode tetap perlu dibaca, dibandingkan dengan kebutuhan sistem, dijalankan, dan diuji untuk mengetahui apakah ada bagian yang belum sesuai.
Pada project ToysRent, konsep OOP seperti encapsulation, inheritance, polymorphism, dan abstract class sudah diterapkan. Selain itu, program juga dilengkapi dengan Exception Handling, I/O Stream, dan Multithreading.
Selama proses pengerjaan, ditemukan beberapa error pada bagian custom exception, penyimpanan file, dan multithreading. Error tersebut diperbaiki sampai program dapat dijalankan dengan hasil `BUILD SUCCESSFUL`.
Walaupun demikian, masih ada beberapa kebutuhan ToysRent yang belum diterapkan secara lengkap. Oleh karena itu, hasil audit ini dapat digunakan sebagai acuan untuk pengembangan program selanjutnya.
----------------------------------------------------------

# Catatan Pengembangan
Program ToysRent yang dibuat masih berupa simulasi dan belum sepenuhnya mencakup seluruh kebutuhan sistem.
Beberapa bagian yang masih dapat dikembangkan adalah:
- Menambahkan penyimpanan data menggunakan database.
- Memastikan nama item unik secara keseluruhan.
- Mengelola tanggal mulai dan tanggal kembali untuk setiap barang.
- Melengkapi pengelolaan kuantitas barang dalam order.
- Menambahkan status untuk setiap barang yang dipesan.
- Melengkapi pengelolaan status order oleh Admin.
- Mengelola ketersediaan setiap barang fisik.
- Mendukung pengiriman dan pengembalian barang secara bertahap.
- Melengkapi data Member sesuai kebutuhan sistem.
Pengembangan tersebut diperlukan agar program ToysRent semakin sesuai dengan requirements yang telah dibuat pada tahap pertama.