// Subclass Layanan: pasang kedua dan seterusnya diskon 20%.
// PERTEMUAN 9: implements DUA interface sekaligus
// (multiple inheritance lewat interface).
public class Unyellowing extends Layanan implements BisaExpress, Bergaransi {
    private static final double DISKON_PASANG_BERIKUTNYA = 0.20;

    public Unyellowing(int kode) {
        super(kode, "Unyellowing", 60000, 4);
    }

    @Override
    public int hitungHarga(int jumlah) {
        if (jumlah <= 0) return 0;
        int hargaBerikutnya = (int) Math.round(getHarga() * (1 - DISKON_PASANG_BERIKUTNYA));
        return getHarga() + hargaBerikutnya * (jumlah - 1);
    }

    @Override
    public int biayaExpress(int jumlah) {
        return 20000 * jumlah;
    }

    @Override
    public int getEstimasiExpress() {
        return 2;
    }

    @Override
    public int getGaransiHari() {
        return 14;
    }

    @Override
    public String getSyaratGaransi() {
        return "Proses ulang gratis kalau sepatu kuning lagi";
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + ", pasang ke-2 dst -20%";
    }
}
