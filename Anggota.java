public class Anggota {
    private String idAnggota; //atribut untuk menyimpan informasi anggota
    private String nama;
    private String alamat;

    public Anggota(String idAnggota, String nama, String alamat) { // konstruktor menginisialisasi nilai awal
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.alamat = alamat;
    }

    // getter untuk mengakses data dari luar class
    public String getIdAnggota() { 
        return idAnggota;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    //method untuk menampilkan
    public void tampilkanInfo() {
        System.out.println("ID Anggota      : " + idAnggota);
        System.out.println("Nama            : " + nama);
        System.out.println("Alamat          : " + alamat);
    }
}