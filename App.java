import java.util.Scanner; // import Scanner untuk menerima input dari user

public class App {

    public static void main(String[] args) {

        // Buat objek linked list dan scanner
        LinkedList daftarBuku = new LinkedList(); // linked list untuk menyimpan data buku
        Scanner scanner = new Scanner(System.in); // scanner untuk membaca input user
        int pilihan; // variabel untuk menyimpan pilihan menu

        // Loop utama program, terus berjalan sampai user memilih keluar
        do {
            // Tampilkan menu
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();    // baca pilihan angka dari user
            scanner.nextLine();             // buang sisa baris agar input berikutnya bersih

            // Eksekusi aksi sesuai pilihan user
            switch (pilihan) {

                case 1: // ---- TAMBAH BUKU ----
                    String lanjut = "y";
                    while (lanjut.equalsIgnoreCase("y")) {
                    System.out.print("Masukkan Kode Buku (maks 5 karakter): ");
                    String kode = scanner.nextLine();

                    System.out.print("Masukkan Judul: ");
                    String judul = scanner.nextLine();

                    System.out.print("Masukkan Penulis: ");
                    String penulis = scanner.nextLine();

                    daftarBuku.tambahBuku(kode, judul, penulis);

                    // Tanya user mau tambah lagi atau kembali ke menu
                    System.out.print("Tambah buku lagi? (y/n): ");
                    lanjut = scanner.nextLine();
                    System.out.println();
                    }
                    break;

                case 2: // ---- HAPUS BUKU TERAKHIR ----
                    daftarBuku.hapusBuku(); // panggil method hapus
                    break;

                case 3: // ---- CARI BUKU ----
                    System.out.print("Masukkan Kode Buku yang dicari: ");
                    String kodeCari = scanner.nextLine(); // baca kode yang mau dicari
                    daftarBuku.cariBuku(kodeCari); // panggil method cari
                    break;

                case 4: // ---- TAMPILKAN SEMUA BUKU ----
                    daftarBuku.tampilkanSemua(); // panggil method tampil semua
                    break;

                case 5: // ---- KELUAR ----
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default: // ---- INPUT TIDAK VALID ----
                    System.out.println("Pilihan tidak valid. Coba lagi.");
            }

        } while (pilihan != 5); // ulangi menu selama user belum pilih 5

        scanner.close(); // tutup scanner setelah program selesai
    }
}
