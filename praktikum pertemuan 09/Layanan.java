// ===========================================================
// PERTEMUAN 8-9: Inheritance
// Layanan sekarang menjadi SUPERCLASS. Isinya data & perilaku
// yang sama untuk semua jenis layanan. Aturan harga khusus
// ditulis di masing-masing SUBCLASS (method overriding).
//
//                  Layanan
//      ________________|________________
//     |          |           |          |
// CuciBiasa  DeepClean  Unyellowing  Repaint   (Hierarchical)
//                |
//         DeepCleanPremium                       (Multilevel)
//
// Interface: BisaExpress   -> CuciBiasa, DeepClean, Unyellowing
//            Bergaransi    -> Unyellowing, Repaint, DeepCleanPremium
// ===========================================================
public class Layanan {
    private int kode;
    private String nama;
    private int harga;          // harga dasar per pasang
    private int estimasiHari;

    public Layanan(int kode, String nama, int harga, int estimasiHari) {
        this.kode = kode;
        this.nama = nama;
        setHarga(harga);
        setEstimasiHari(estimasiHari);
    }

    public int getKode() { return kode; }
    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public int getEstimasiHari() { return estimasiHari; }

    public boolean setHarga(int harga) {
        if (harga < 1000) return false;
        this.harga = harga;
        return true;
    }

    public boolean setEstimasiHari(int estimasiHari) {
        if (estimasiHari < 1 || estimasiHari > 14) return false;
        this.estimasiHari = estimasiHari;
        return true;
    }

    // Aturan harga default: harga x jumlah pasang.
    // Subclass boleh menimpa (override) method ini.
    public int hitungHarga(int jumlah) {
        return harga * jumlah;
    }

    // Keterangan singkat aturan harga (di-override subclass)
    public String getKeterangan() {
        return "Rp " + harga + "/pasang";
    }

    public void tampilkanInfo() {
        String label = "";
        if (this instanceof BisaExpress) {
            label += " [Express " + ((BisaExpress) this).getEstimasiExpress() + " hari]";
        }
        if (this instanceof Bergaransi) {
            label += " [Garansi " + ((Bergaransi) this).getGaransiHari() + " hari]";
        }
        System.out.printf("%d. %-18s %d hari  | %s%s%n", kode, nama, estimasiHari, getKeterangan(), label);
    }
}
