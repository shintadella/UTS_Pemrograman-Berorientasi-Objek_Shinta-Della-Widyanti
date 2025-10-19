public abstract class BahanPustaka { // parent class untuk buku dan majalah / turunan memiliki detail berbeda
    private String idPustaka; //atribut
    private String judul;
    private String pengarang;

    //konstruktor berparameter
    public BahanPustaka(String idPustaka, String judul, String pengarang) {
        this.idPustaka = idPustaka;
        this.judul = judul;
        this.pengarang = pengarang;
    }

    //getter akses baca ke luar class
    public String getIdPustaka() {
        return idPustaka;
    }

    public String getJudul() {
        return judul;
    } 

    public String getPengarang()  {
        return pengarang;
    }

    //method di override subclass
    public abstract void tampilkanInfo(); 

}