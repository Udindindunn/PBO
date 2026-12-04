// ===========================================================
// Transaksi (encapsulation, validasi, referensi dari 5-7,
// overriding dari pertemuan 8)
// PERTEMUAN 9: memakai interface.
// - Kalau layanan instanceof BisaExpress, transaksi bisa express.
// - Kalau layanan instanceof Bergaransi, struk mencetak garansi.
// ===========================================================
public class Transaksi {
    private static final double DISKON_BANYAK = 0.10;
    private static final int MIN_PASANG_DISKON = 3;
    private static final int MAKS_PASANG = 20;
    private static final String[] URUTAN_STATUS = {"DITERIMA", "DICUCI", "SELESAI", "DIAMBIL"};

    private String nomorNota;
    private Pelanggan pelanggan;
    private Layanan layanan;
    private int jumlah;
    private int bayar;
    private int indexStatus;
    private int potonganPoin;   // dalam rupiah
    private boolean express;

    public Transaksi(String nomorNota, Pelanggan pelanggan, Layanan layanan) {
        this.nomorNota = nomorNota;
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        this.indexStatus = 0; // DITERIMA
    }

    public boolean setJumlah(int jumlah) {
        if (jumlah < 1 || jumlah > MAKS_PASANG) {
            return false;
        }
        this.jumlah = jumlah;
        return true;
    }

    public void setPotonganPoin(int potonganPoin) {
        if (potonganPoin >= 0 && potonganPoin <= hitungSubtotal() - hitungPotongan()) {
            this.potonganPoin = potonganPoin;
        }
    }

    public int getPotonganPoin() { return potonganPoin; }

    // Express hanya boleh kalau layanannya implements BisaExpress
    public boolean setExpress(boolean express) {
        if (express && !(layanan instanceof BisaExpress)) {
            return false;
        }
        this.express = express;
        return true;
    }

    public boolean isExpress() { return express; }

    public int hitungBiayaExpress() {
        if (!express) return 0;
        return ((BisaExpress) layanan).biayaExpress(jumlah);
    }

    public int getEstimasiHari() {
        if (express) return ((BisaExpress) layanan).getEstimasiExpress();
        return layanan.getEstimasiHari();
    }

    public boolean setBayar(int bayar) {
        if (bayar < hitungTotal()) {
            return false;   // uang kurang, ditolak
        }
        this.bayar = bayar;
        return true;
    }

    // Status hanya bisa maju satu langkah
    public boolean majukanStatus() {
        if (indexStatus >= URUTAN_STATUS.length - 1) {
            return false;
        }
        indexStatus++;
        return true;
    }

    public String getNomorNota() { return nomorNota; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Layanan getLayanan() { return layanan; }
    public int getJumlah() { return jumlah; }
    public int getBayar() { return bayar; }
    public String getStatus() { return URUTAN_STATUS[indexStatus]; }
    public static int getMaksPasang() { return MAKS_PASANG; }

    public int hitungSubtotal() {
        return layanan.hitungHarga(jumlah);   // versi subclass yang dijalankan
    }

    public double hitungPersenDiskon() {
        double diskon = 0;
        if (jumlah >= MIN_PASANG_DISKON) {
            diskon = DISKON_BANYAK;
        }
        // Diskon tambahan tergantung jenis pelanggan (polimorfisme sederhana)
        return diskon + pelanggan.getDiskonTambahan();
    }

    public int hitungPotongan() {
        return (int) Math.round(hitungSubtotal() * hitungPersenDiskon());
    }

    public int hitungTotal() {
        return hitungSubtotal() - hitungPotongan() - potonganPoin + hitungBiayaExpress();
    }

    public int hitungKembalian() {
        return bayar - hitungTotal();
    }

    public void tampilkanStruk() {
        System.out.println("\n=======================================");
        System.out.println("       LAUNDRY SEPATU - STRUK");
        System.out.println("=======================================");
        System.out.println("No. Nota    : " + nomorNota);
        System.out.println("Pelanggan   : " + pelanggan.getLabel());
        System.out.println("No. HP      : " + pelanggan.getNoHp());
        System.out.println("Layanan     : " + layanan.getNama());
        System.out.println("Jumlah      : " + jumlah + " pasang");
        System.out.println("Ketentuan   : " + layanan.getKeterangan());
        System.out.println("Estimasi    : " + getEstimasiHari() + " hari" + (express ? " (EXPRESS)" : ""));
        System.out.println("Status      : " + getStatus());
        System.out.println("---------------------------------------");
        System.out.println("Subtotal    : Rp " + hitungSubtotal());
        System.out.println("Diskon      : " + Math.round(hitungPersenDiskon() * 100) + "% (- Rp " + hitungPotongan() + ")");
        if (express) {
            System.out.println("Biaya express: + Rp " + hitungBiayaExpress());
        }
        if (potonganPoin > 0) {
            System.out.println("Tukar poin  : - Rp " + potonganPoin);
        }
        System.out.println("TOTAL       : Rp " + hitungTotal());
        System.out.println("Bayar       : Rp " + bayar);
        System.out.println("Kembalian   : Rp " + hitungKembalian());
        if (pelanggan instanceof Member) {
            System.out.println("Sisa poin   : " + ((Member) pelanggan).getPoin());
        }
        if (layanan instanceof Bergaransi) {
            Bergaransi g = (Bergaransi) layanan;
            System.out.println("Garansi     : " + g.getGaransiHari() + " hari");
            System.out.println("              " + g.getSyaratGaransi());
        }
        System.out.println("=======================================");
        System.out.println("      Terima kasih sudah mencuci!");
        System.out.println("=======================================\n");
    }

    public void tampilkanRingkas() {
        System.out.printf("%-7s %-22s %-18s %2d psg  Rp %-7d %s%n",
                nomorNota, pelanggan.getLabel(), layanan.getNama(), jumlah, hitungTotal(), getStatus());
    }
}
