public class LinkedList {

    Node head;
    
    // Menyimpan jumlah total buku yang ada di daftar
    int jumlahBuku;

    public LinkedList() {
        this.head       = null;
        this.jumlahBuku = 0;
    }

    // OPERASI 1: TAMBAH BUKU (di akhir daftar)
    public void tambahBuku(String kodeBuku, String judul, String penulis) {

    // Validasi: kodeBuku tidak boleh lebih dari 5 karakter
    if (kodeBuku.length() > 5) {
        System.out.println("Gagal! Kode buku maksimal 5 karakter.");
        return; // hentikan proses penambahan
    }

    // Validasi: cek apakah kodeBuku sudah ada di daftar
    Node cek = head;
    while (cek != null) {
        if (cek.kodeBuku.equalsIgnoreCase(kodeBuku)) {
            System.out.println("Gagal! Kode buku \"" + kodeBuku + "\" sudah digunakan.");
            return; // hentikan jika duplikat
        }
        cek = cek.next; // lanjut cek node berikutnya
    }

    // Buat node baru dengan data yang diberikan
    Node nodeBaru = new Node(kodeBuku, judul, penulis);

    // Jika daftar masih kosong, node baru langsung jadi head
    if (head == null) {
        head = nodeBaru;
    } else {
        // Telusuri linked list sampai node terakhir (yang next-nya null)
        Node current = head;
        while (current.next != null) {
            current = current.next; // pindah ke node berikutnya
        }
        // Sambungkan node terakhir ke node baru
        current.next = nodeBaru;
    }

    jumlahBuku++; // tambah hitungan buku
    System.out.println("Data berhasil ditambahkan!");
}

    // OPERASI 2: HAPUS BUKU TERAKHIR (Pop)
    public void hapusBuku() {

        // Jika daftar kosong, tidak ada yang bisa dihapus
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        // Jika hanya ada 1 buku, langsung kosongkan daftar
        if (head.next == null) {
            System.out.println("Buku \"" + head.judul + "\" berhasil dihapus.");
            head = null;
        } else {
            Node current = head;
            while (current.next.next != null) {
                current = current.next; // maju selama masih ada 2 node ke depan
            }
            // Hapus node terakhir dengan memutus sambungan
            System.out.println("Buku \"" + current.next.judul + "\" berhasil dihapus.");
            current.next = null;
        }

        jumlahBuku--; // kurangi hitungan buku
    }

    // OPERASI 3: CARI BUKU berdasarkan kodeBuku
    public void cariBuku(String kodeBuku) {

        // Mulai penelusuran dari node pertama
        Node current = head;

        // Telusuri satu per satu selama belum sampai akhir
        while (current != null) {
            // Bandingkan kodeBuku
            if (current.kodeBuku.equalsIgnoreCase(kodeBuku)) {
                // Buku ditemukan, tampilkan detailnya
                System.out.println("Buku ditemukan!");
                System.out.println("Kode   : " + current.kodeBuku);
                System.out.println("Judul  : " + current.judul);
                System.out.println("Penulis: " + current.penulis);
                return;
            }
            current = current.next;
        }

        // Jika loop selesai dan tidak ditemukan
        System.out.println("Buku tidak ditemukan.");
    }

    // OPERASI 4: TAMPILKAN SEMUA BUKU
    public void tampilkanSemua() {

        // Jika daftar kosong
        if (head == null) {
            System.out.println("Daftar buku masih kosong.");
            return;
        }

        System.out.println("Daftar Buku:");
        System.out.println("------------------------------------------------------------");

        // Telusuri semua node dari head sampai null
        Node current = head;
        while (current != null) {
            System.out.println("Kode: " + current.kodeBuku +
                               " | Judul: " + current.judul +
                               " | Penulis: " + current.penulis);
            current = current.next; // pindah ke node berikutnya
        }

        System.out.println("------------------------------------------------------------");
        System.out.println("Total Buku: " + jumlahBuku); // tampilkan total di akhir
    }
    
}
