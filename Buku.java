public class Buku extends BahanPustaka { //turunan dari bahanpustaka / inheritance
    private String penerbit;
    private int jumlahHal; 
    
    //konstruktor  menginisialisasi saat objek baru dibuat 
    public Buku(String idPustaka, String judul, String pengarang,String penerbit, int jumlahHal) { // memanggil konstruktor bahanpustaka
        super(idPustaka, judul, pengarang); // memanggil parent
        this.jumlahHal = jumlahHal;
        this.penerbit = penerbit;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public int getJumlahHal() {
        return jumlahHal;
    }

    //override  
    public void tampilkanInfo() {
        System.out.println("ID Pustaka      : " + getIdPustaka());
        System.out.println("Judul           : " + getJudul()); 
        System.out.println("Pengarang       : " + getPengarang());
        System.out.println("Penerbit        : " + penerbit);
        System.out.println("Jumlah Hal      : " + jumlahHal);
    }

    // overloading memiliki nama sama parametr berbeda
    public void info(String kategori) {
        System.out.println("Kategori Buku: " + kategori);
    }

    public void info(String kategori, int stok) {
        System.out.println("Kategori Buku: " + kategori + ", Jumlah Stok: " + stok);
    }
}
