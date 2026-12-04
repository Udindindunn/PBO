// Class Transaksi6
public class Transaksi6 {
    private Pelanggan6 pelanggan;
    private Layanan6 layanan;
    private int jumlah;
    private int bayar;

    // Constructor
    public Transaksi6() {}

    public Transaksi6(Pelanggan6 pelanggan, Layanan6 layanan, int jumlah) {
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        this.jumlah = jumlah;
    }

    // Setter
    public void setPelanggan(Pelanggan6 pelanggan) { this.pelanggan = pelanggan; }
    public void setLayanan(Layanan6 layanan) { this.layanan = layanan; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public void setBayar(int bayar) { this.bayar = bayar; }

    // Getter
    public Pelanggan6 getPelanggan() { return pelanggan; }
    public Layanan6 getLayanan() { return layanan; }
    public int getJumlah() { return jumlah; }
    public int getBayar() { return bayar; }

    // Validasi input
    public boolean isValid() {
        return layanan != null && jumlah > 0;
    }

    // Perhitungan
    public int hitungSubtotal() {
        return layanan.getHarga() * jumlah;
    }

    public double hitungDiskon() {
        double diskon = 0;
        if (jumlah >= 3) {
            diskon = 0.10;
        }
        if (pelanggan.isMember()) {
            diskon = diskon + 0.05;
        }
        return diskon;
    }

    public int hitungTotal() {
        int subtotal = hitungSubtotal();
        return (int) (subtotal - subtotal * hitungDiskon());
    }

    public int hitungKembalian() {
        return bayar - hitungTotal();
    }

    // Menampilkan struk
    public void tampilkanStruk() {
        System.out.println("\n========== STRUK ==========");
        System.out.println("Pelanggan6 : " + pelanggan.getNama() + (pelanggan.isMember() ? " (Member)" : ""));
        System.out.println("Layanan6   : " + layanan.getNama());
        System.out.println("Harga     : Rp " + layanan.getHarga() + " x " + jumlah);
        System.out.println("Subtotal  : Rp " + hitungSubtotal());
        System.out.println("Diskon    : " + (int) (hitungDiskon() * 100) + "%");
        System.out.println("TOTAL     : Rp " + hitungTotal());
        System.out.println("Bayar     : Rp " + bayar);
        System.out.println("Kembalian : Rp " + hitungKembalian());
        System.out.println("===== Terima kasih! =====\n");
    }
}
