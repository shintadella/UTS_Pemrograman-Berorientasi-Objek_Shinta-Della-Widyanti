import java.util.ArrayList;

public class Rak {
    private String kodeRak;
    private String lokasi;
    private ArrayList<BahanPustaka> daftarPustaka; //daftar b/m di rak

    //konstruktor
    public Rak(String kodeRak, String lokasi) {
        this.kodeRak = kodeRak;
        this.lokasi = lokasi;
        this.daftarPustaka = new ArrayList<>();
    }
    
    public void tambahPustaka(BahanPustaka pustaka) {
        daftarPustaka.add(pustaka);
    }

    public void tampilkanIsiRak() {
        System.out.println("\n=== RAK " + kodeRak + " (" + lokasi + ") ===");
        
        for (BahanPustaka bp : daftarPustaka) {
            bp.tampilkanInfo();
            System.out.println("----------------------------");
        }
    }
}