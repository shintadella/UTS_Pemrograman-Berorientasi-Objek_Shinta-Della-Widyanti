public class MainPerpustakaan {
    public static void main(String[] args) {

        //method buku /majalah
        Buku buku1 = new Buku("B001", "Pemrograman Web", "Andi Setiawan", "Erlangga", 250);
        Buku buku2 = new Buku("B002", "Basis Data", "Lina Agustina", "Gramedia", 300);
        Majalah majalah1 = new Majalah("M001", "Teknologi", "Budi Santoso", 15, "Oktober 2025");

        //membuat rak dan menambah pustaka 
        Rak rak1 = new Rak("R01", "Lantai 1");
        rak1.tambahPustaka(buku1);
        rak1.tambahPustaka(majalah1);
        rak1.tampilkanIsiRak();

        Anggota anggota1 = new Anggota("A001", "Shinta Della", "Malang");

        Peminjaman pinjam1 = new Peminjaman("P001", "10-10-2025", "17-10-2025", anggota1);
        pinjam1.tambahPinjaman(buku1);
        pinjam1.tambahPinjaman(buku2);
        pinjam1.tampilkanInfo();

        //contoh overloading 
        buku1.info("Pemrograman");
        buku2.info("Pemrograman", 5);
    }
}
