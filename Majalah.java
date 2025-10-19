public class Majalah extends BahanPustaka {
    private int edisi;
    private String bulanTerbit;

    public Majalah(String idPustaka, String judul, String pengarang, int edisi, String bulanTerbit) {
        super(idPustaka, judul, pengarang); // super untuk memanggil atribut dari bp
        this.edisi = edisi;
        this.bulanTerbit = bulanTerbit;
    }

    public int getEdisi() {
        return edisi;
    }

    public String getBulanTerbit() {
        return bulanTerbit;
    }
    
    //override
    public void tampilkanInfo() {
        System.out.println("ID Pustaka      : " + getIdPustaka());
        System.out.println("Judul           : " + getJudul());
        System.out.println("Pengarang       : " + getPengarang());
        System.out.println("Edisi           : " + edisi);
        System.out.println("Bulan Terbit    : " + bulanTerbit);
    }
}
