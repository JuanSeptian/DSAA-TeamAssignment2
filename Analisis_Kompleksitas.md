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
