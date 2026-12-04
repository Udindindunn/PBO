// Subclass Layanan: pembersihan menyeluruh sampai sol & tali.
// Harga dihitung normal, tapi ada keterangan tambahan.
// PERTEMUAN 9: implements BisaExpress, dan menjadi superclass
// untuk DeepCleanPremium (multilevel).
public class DeepClean extends Layanan implements BisaExpress {

    public DeepClean(int kode) {
        super(kode, "Deep Clean", 45000, 3);
    }

    // Constructor protected untuk dipakai subclass di pertemuan berikutnya
    protected DeepClean(int kode, String nama, int harga, int estimasiHari) {
        super(kode, nama, harga, estimasiHari);
    }

    @Override
    public int biayaExpress(int jumlah) {
        return 15000 * jumlah;
    }

    @Override
    public int getEstimasiExpress() {
        return 1;
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + ", termasuk sol & tali";
    }
}
