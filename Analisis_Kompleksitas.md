## 2. Analisis Kompleksitas Operasi Array

Dalam program `PlaylistArray.java`, *n* menyatakan jumlah lagu yang tersimpan dalam playlist. Kapasitas array adalah 10 lagu. Analisis ini menggunakan kasus terburuk dan menganggap waktu untuk membaca, membandingkan, atau menampilkan data satu lagu tetap.

Pada operasi O(1), jumlah langkah tidak bergantung pada banyaknya lagu. Pada operasi O(n) dalam tabel ini, jumlah langkah dapat bertambah sebanding dengan banyaknya lagu.

| Operasi | Kompleksitas | Penjelasan |
| --- | :---: | --- |
| Traversal | **O(n)** | Method `tampilkanSemuaLagu()` menggunakan perulangan dari indeks 0 sampai `jumlahLagu - 1`. Setiap lagu ditampilkan satu kali. |
| Searching | **O(n)** | Method `cariLagu()` memeriksa judul satu per satu dengan linear search. Jika lagu berada di posisi terakhir atau tidak ditemukan, program memeriksa semua lagu. |
| Insertion | **O(1)** | Method `tambahLagu()` memeriksa kapasitas terlebih dahulu. Jika masih ada tempat, program langsung menyimpan lagu di `playlist[jumlahLagu]`, lalu menjalankan `jumlahLagu++`. Program tidak perlu menelusuri array untuk mencari posisi kosong. |
| Deletion | **O(n)** | Method `hapusLagu()` mencari judul yang diminta. Jika cocok, program menggeser lagu-lagu berikutnya satu posisi ke kiri, lalu keluar dari method dengan `return`. Jika lagu ditemukan pada urutan ke-k, ada k perbandingan judul dan n − k pergeseran. Jumlah keduanya adalah n. |

### Contoh penghapusan lagu

Misalnya, playlist berisi 6 lagu dengan judul berbeda. Untuk menghapus lagu kedua, program membandingkan 2 judul dan menggeser 4 lagu. Jika yang dihapus adalah lagu terakhir, program membandingkan 6 judul tanpa menggeser lagu. Pada kedua contoh ini, jumlah perbandingan dan pergeseran sama dengan jumlah lagu, yaitu 6. Jadi, kompleksitas penghapusan tetap O(n) meskipun ada dua perulangan.

## 3. Analisis Kompleksitas Pengurutan (Bubble Sort)

Pada method `urutkanLaguBerdasarkanDurasi()`, pengurutan lagu berdasarkan durasi dari yang paling pendek ke paling panjang dilakukan menggunakan algoritma Bubble Sort. Algoritma ini termasuk dalam kategori **O(n²)** karena menggunakan dua perulangan bersarang (nested loop).

Perulangan luar (`i`) berjalan sebanyak `n - 1` kali untuk mengatur jumlah tahap pengurutan. Di dalam setiap tahap tersebut, perulangan dalam (`j`) berjalan dari indeks `0` sampai `n - 2 - i` (kondisi `j < n - 1 - i`) untuk membandingkan durasi dua lagu yang bersebelahan dan menukar posisinya jika urutan belum sesuai.

Jika dihitung jumlah perbandingan yang terjadi pada seluruh tahap, maka total perbandingannya adalah:

`(n - 1) + (n - 2) + (n - 3) + ... + 1 = n(n - 1) / 2 = (n² - n) / 2`

Dalam notasi Big O, konstanta pembagi `1/2` dan suku yang lebih kecil (`n`) diabaikan karena pengaruh suku pangkat tertinggi (`n²`) jauh lebih besar saat jumlah data bertambah. Oleh karena itu, kompleksitas waktu Bubble Sort adalah **O(n²)**.

### Contoh pengurutan lagu

Misalnya playlist berisi 5 lagu. Pada tahap pertama dilakukan 4 kali perbandingan, tahap kedua 3 kali, tahap ketiga 2 kali, dan tahap keempat 1 kali. Total perbandingan yang dilakukan adalah `4 + 3 + 2 + 1 = 10` kali. Jika jumlah lagu menjadi 10, total perbandingannya meningkat menjadi `9 + 8 + ... + 1 = 45` kali. Dari contoh ini terlihat bahwa pertambahan jumlah perbandingan mengikuti pola kuadrat terhadap jumlah lagu `n`.
