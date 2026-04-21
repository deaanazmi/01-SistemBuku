public class Node {

    String kodeBuku;  // kode buku, maks 5 karakter
    String judul;     // judul buku
    String penulis;   // nama penulis

    // Pointer yang menunjuk ke node berikutnya (null jika node terakhir)
    Node next;

    // Constructor: membuat node baru dengan data yang diberikan
    public Node(String kodeBuku, String judul, String penulis) {
        this.kodeBuku = kodeBuku;
        this.judul    = judul;
        this.penulis  = penulis;
        this.next     = null; 
    }
    
}
