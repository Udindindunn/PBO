// Class Layanan6
public class Layanan6 {
    private int kode;
    private String nama;
    private int harga;

    // Constructor
    public Layanan6() {}

    public Layanan6(int kode, String nama, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    // Setter
    public void setKode(int kode) { this.kode = kode; }
    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(int harga) { this.harga = harga; }

    // Getter
    public int getKode() { return kode; }
    public String getNama() { return nama; }
    public int getHarga() { return harga; }
}
