// ===========================================================
// PERTEMUAN 9: Multilevel + Hybrid Inheritance
// Layanan -> DeepClean -> DeepCleanPremium
// DeepCleanPremium mewarisi semua isi DeepClean (termasuk
// implementasi BisaExpress), lalu menambah interface Bergaransi.
// ===========================================================
public class DeepCleanPremium extends DeepClean implements Bergaransi {
    private static final int BIAYA_PROTEKTOR = 10000;   // per pasang

    public DeepCleanPremium(int kode) {
        super(kode, "Deep Clean Premium", 65000, 3);   // ke constructor protected DeepClean
    }

    @Override
    public int hitungHarga(int jumlah) {
        return super.hitungHarga(jumlah) + BIAYA_PROTEKTOR * jumlah;
    }

    // Express premium lebih lama dari DeepClean biasa (override method warisan)
    @Override
    public int getEstimasiExpress() {
        return 2;
    }

    @Override
    public int getGaransiHari() {
        return 7;
    }

    @Override
    public String getSyaratGaransi() {
        return "Cuci ulang gratis kalau masih ada noda";
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " + parfum & water repellent (Rp "
                + BIAYA_PROTEKTOR + "/pasang)";
    }
}
