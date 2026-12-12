import java.util.Locale;
import java.util.Scanner;

public class PlaylistArray {

    // Atribut playlist
    private static final int KAPASITAS = 10;
    private Lagu[] playlist = new Lagu[KAPASITAS];
    private int jumlahLagu = 0;

    // Scanner untuk menerima input user dengan format desimal berupa titik
    private Scanner input = new Scanner(System.in).useLocale(Locale.US);

    // Traversal untuk menampilkan seluruh lagu
    public void tampilkanSemuaLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
        } else {
            System.out.println("=== DAFTAR LAGU ===\n");

            for (int i = 0; i < jumlahLagu; i++) {
                System.out.println("Lagu ke-" + (i + 1));
                playlist[i].tampilkanInfo();
                System.out.println();
            }
        }
    }

    // Insertion untuk menambahkan lagu baru
    public void tambahLagu() {
        if (jumlahLagu >= KAPASITAS) {
            System.out.println("Playlist sudah penuh!");
        } else {
            // Menerima input data lagu dari user
            System.out.print("Masukkan judul lagu : ");
            String judul = input.nextLine();

            System.out.print("Masukkan artis      : ");
            String artis = input.nextLine();

            System.out.print("Masukkan durasi     : ");
            double durasi = input.nextDouble();
            input.nextLine(); // Mengonsumsi sisa baris input

            // Menyimpan lagu baru ke dalam array playlist
            Lagu laguBaru = new Lagu(judul, artis, durasi);
            playlist[jumlahLagu] = laguBaru;

            // Memperbarui jumlah lagu
            jumlahLagu++;

            System.out.println("Lagu berhasil ditambahkan!");
        }
    }

    // Linear Search untuk mencari lagu berdasarkan judul
    public void cariLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
        } else {
            // Menerima judul lagu yang ingin dicari
            System.out.print("Masukkan judul lagu yang dicari : ");
            String judulYangDicari = input.nextLine();

            for (int i = 0; i < jumlahLagu; i++) {
                String judulLagu = playlist[i].getJudul();

                // Membandingkan judul lagu dengan input user
                if (judulLagu.equalsIgnoreCase(judulYangDicari)) {
                    System.out.println("Lagu ditemukan!");
                    playlist[i].tampilkanInfo();
                    return; // Menghentikan pencarian
                }
            }

            System.out.println("Lagu tidak ditemukan!");
        }
    }

    // Deletion untuk menghapus lagu berdasarkan judul
    public void hapusLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
        } else {
            // Menerima judul lagu yang ingin dihapus
            System.out.print("Masukkan judul lagu yang ingin dihapus : ");
            String judulYangDihapus = input.nextLine();

            for (int i = 0; i < jumlahLagu; i++) {
                String judulLagu = playlist[i].getJudul();

                // Membandingkan judul lagu dengan input user
                if (judulLagu.equalsIgnoreCase(judulYangDihapus)) {

                    // Menggeser lagu setelahnya ke kiri
                    for (int j = i; j < jumlahLagu - 1; j++) {
                        playlist[j] = playlist[j + 1];
                    }

                    playlist[jumlahLagu - 1] = null; // Mengosongkan indeks terakhir
                    jumlahLagu--; // Memperbarui jumlah lagu

                    System.out.println("Lagu berhasil dihapus!");
                    return; // Menghentikan penghapusan
                }
            }

            System.out.println("Lagu tidak ditemukan!");
        }
    }

    // Mengurutakan lagu berdasarkan durasi secara ascending dengan Bubble Sort
    public void urutkanLaguBerdasarkanDurasi() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong, tidak ada lagunya untuk diurut.");
        } else {
            // Menampilkan daftar lagu sebelum diurutkan (sesuai soal karena diminta view before-after)
            System.out.println("=== SEBELUM DIURUTKAN ===\n");
            for (int i = 0; i < jumlahLagu; i++) {
                System.out.println("Lagu ke-" + (i + 1));
                playlist[i].tampilkanInfo();
                System.out.println();
            }

            // Proses Bubble Sort untuk membandingkan durasi lagu yang berseblahan
            for (int i = 0; i < jumlahLagu - 1; i++) {
                for (int j = 0; j < jumlahLagu - 1 - i; j++) {
                    // Kemudan apabilla durasi lagu dikiri lebih besar maka posisinya ditukar
                    if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {
                        Lagu temp = playlist[j];
                        playlist[j] = playlist[j + 1];
                        playlist[j + 1] = temp;
                    }
                }
            }

            // Menampilkan daftar lagu sesudah diurutkan berdasarkan durasi (sesuai soal karena diminta view before-after)
            System.out.println("=== SESUDAH DIURUTKAN ===\n");
            for (int i = 0; i < jumlahLagu; i++) {
                System.out.println("Lagu ke-" + (i + 1));
                playlist[i].tampilkanInfo();
                System.out.println();
            }
        }
    }
    
    // Menampilkan pilihan menu playlist
    public void tampilkanMenu() {
        System.out.print("=== MENU PLAYLIST MUSIK ===\n"
                + "1. Tampilkan semua lagu\n"
                + "2. Tambah lagu baru\n"
                + "3. Hapus lagu berdasarkan judul\n"
                + "4. Cari lagu berdasarkan judul\n"
                + "5. Urutkan lagu berdasarkan durasi\n"
                + "6. Keluar\n"
                + "\n"
                + "Pilih menu : ");
    }
    
    // Menjalankan menu playlist secara berulang hingga user memilih keluar
    public void jalankanMenu() {
        int menuYangDipilih;

        do {
            tampilkanMenu();

            // Menerima pilihan menu dari user
            menuYangDipilih = input.nextInt();
            input.nextLine(); // Mengonsumsi sisa baris input

            // Menjalankan operasi berdasarkan pilihan user
            switch (menuYangDipilih) {
                case 1:
                    tampilkanSemuaLagu(); // Traversal
                    break;
                case 2:
                    tambahLagu(); // Insertion
                    break;
                case 3:
                    hapusLagu(); // Deletion
                    break;
                case 4:
                    cariLagu(); // Searching
                    break;
                case 5:
                    urutkanLaguBerdasarkanDurasi(); // Sorting
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan program kami:>");
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid!");
                    break;
            }

        } while (menuYangDipilih != 6); // Mengulang menu sampai user memilih keluar
    }
    
    // Menjalankan program playlist musik
    public static void main(String[] args) {
        PlaylistArray playlist = new PlaylistArray();
        playlist.jalankanMenu();
    }

}
