// Subclass Layanan: cuci 5 pasang, bayar 4 (pasangan ke-5 gratis).
// PERTEMUAN 9: implements BisaExpress (bisa selesai 1 hari).
public class CuciBiasa extends Layanan implements BisaExpress {
    private static final int BELI = 5;

    public CuciBiasa(int kode) {
        super(kode, "Cuci Biasa", 25000, 2);   // memanggil constructor superclass
    }

    @Override
    public int hitungHarga(int jumlah) {
        int gratis = jumlah / BELI;            // tiap 5 pasang, 1 gratis
        return getHarga() * (jumlah - gratis);
    }

    @Override
    public int biayaExpress(int jumlah) {
        return 10000 * jumlah;
    }

    @Override
    public int getEstimasiExpress() {
        return 1;
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + ", tiap 5 pasang gratis 1";
    }
}
