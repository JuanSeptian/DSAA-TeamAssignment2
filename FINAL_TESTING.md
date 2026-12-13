# Final Testing — Team Assignment 2

Pengujian aktual pada 13 Desember 2026 menggunakan OpenJDK 21.
Kode yang diuji sama dengan kode Java pada main (blob SHA PlaylistArray.java: `7faefcc3cfee45340ac81ac1b6d1754660f66a0a`, Lagu.java: `6ba69f13f6ebd9c0eafe1264ea0fb19836a221ff`).

## Kompilasi dan eksekusi

```sh
javac -encoding UTF-8 -Xlint:all PlaylistArray.java Lagu.java
java PlaylistArray
```

Kompilasi berhasil tanpa pesan error atau warning.

| No. | Skenario | Hasil yang diperiksa | Status |
| --- | --- | --- | --- |
| 1 | Playlist kosong | Traversal, pencarian, penghapusan, sorting menampilkan pesan kosong | PASS |
| 2 | Operasi array | Tambah 3 lagu; pencarian tanpa membedakan kapital; pencarian dan penghapusan judul tidak ditemukan; hapus elemen tengah; traversal menunjukkan dua lagu tersisa berurutan | PASS |
| 3 | Sorting | Sebelum: C (4.2), B (3.5), A (2.1), B2 (3.5); sesudah: A, B, B2, C | PASS |
| 4 | Kapasitas | Tambah 10 lagu, penambahan ke-11 ditolak, hapus lagu pertama, tambah satu lagu baru, daftar tetap berisi 10 lagu | PASS |
| 5 | Penghapusan batas | Hapus elemen awal, akhir, kemudian elemen terakhir; playlist kembali kosong | PASS |
| 6 | Sorting satu lagu | Lagu tetap sama dan tidak terjadi error | PASS |
| 7 | Menu angka tidak valid | Input 9 dan 0 ditolak; menu tetap berjalan dan dapat keluar | PASS |
| 8 | Menu nonangka | Input abc ditolak tanpa exception; menu tetap berjalan | PASS |
| 9 | Durasi nonangka | Input abc ditolak; input ulang 1.5 diterima dan lagu tersimpan | PASS |

## Perbaikan

Pengujian awal menemukan InputMismatchException saat input menu atau durasi berupa huruf. Validasi input ditambahkan; durasi harus berupa angka positif dan finite. Algoritma traversal, insertion, linear search, shifting deletion, dan Bubble Sort dipertahankan.

## Catatan pengumpulan

- Delapan screenshot telah diperiksa secara visual dan menunjukkan insertion, traversal, searching, deletion, batas kapasitas, menu tidak valid, keluar, serta sorting sebelum/sesudah. Screenshot 01–07 dibuat sebelum integrasi sorting (menu keluar nomor 5); screenshot 08 menunjukkan menu final dengan sorting nomor 5 dan keluar nomor 6. Untuk konsistensi tampilan pada laporan akhir, disarankan mengambil ulang screenshot 01–07 dari program final.
- Identitas kelompok (nama, NIM, kelas) harus dilengkapi pada header file Java versi pengumpulan LMS. Data lengkap belum dikonfirmasi; jangan menerbitkan NIM anggota tanpa persetujuan mereka di repository publik.
- File Java, laporan analisis kompleksitas, screenshot, serta link GitHub perlu diunggah ke LMS sesuai instruksi tugas. Pengujian ini bukan bukti bahwa tugas telah diunggah ke LMS.
