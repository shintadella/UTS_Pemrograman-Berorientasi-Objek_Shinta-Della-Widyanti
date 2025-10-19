import java.util.ArrayList;

public class Peminjaman {
    private String idPeminjaman;
    private String tanggalPinjam;
    private String tanggalKembali;
    private Anggota anggota; // peminjam memiliki anggota
    private ArrayList<BahanPustaka> daftarPinjaman;

    //konstruktor
    public Peminjaman(String idPeminjaman, String tanggalPinjam, String tanggalKembali, Anggota anggota) {
        this.idPeminjaman = idPeminjaman;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
        this.anggota = anggota; 
        this.daftarPinjaman = new ArrayList<>();
    }

    //method tambah bahanp ke p
    public void tambahPinjaman(BahanPustaka pustaka) {
        daftarPinjaman.add(pustaka);
    }

    public void tampilkanInfo() {
        System.out.println("\n=== DATA PEMINJAMAN ===");
        System.out.println("ID Peminjaman : " + idPeminjaman);
        System.out.println("Tanggal Pinjam: " + tanggalPinjam);
        System.out.println("Tanggal Kembali: " + tanggalKembali);
        System.out.println("Nama Anggota  : " + anggota.getNama());
        System.out.println("\nDaftar Buku/Majalah yang Dipinjam:");

        // loop menampilkan semua bp 
        for (BahanPustaka bp : daftarPinjaman) {
            bp.tampilkanInfo();
            System.out.println("----------------------------");
        }
    }
}