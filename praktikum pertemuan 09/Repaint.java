// Subclass Layanan: ada biaya cat sekali per transaksi.
// PERTEMUAN 9: implements Bergaransi (tidak bisa express).
public class Repaint extends Layanan implements Bergaransi {
    private int biayaCat;

    public Repaint(int kode) {
        super(kode, "Repaint", 100000, 5);
        this.biayaCat = 15000;
    }

    public int getBiayaCat() { return biayaCat; }

    @Override
    public int hitungHarga(int jumlah) {
        return super.hitungHarga(jumlah) + biayaCat;   // pakai rumus superclass + tambahan
    }

    @Override
    public int getGaransiHari() {
        return 30;
    }

    @Override
    public String getSyaratGaransi() {
        return "Touch up gratis kalau cat mengelupas";
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " + biaya cat Rp " + biayaCat;
    }
}
