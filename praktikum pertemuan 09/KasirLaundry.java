import java.util.Scanner;

// ===============================================================
// PROJEK: Sistem Kasir Laundry Sepatu
// Pertemuan 9: Inheritance Detail (Case Study)
// ---------------------------------------------------------------
// Yang diterapkan:
// - Single       : Member extends Pelanggan
// - Hierarchical : CuciBiasa, DeepClean, Unyellowing, Repaint
//                  extends Layanan
// - Multilevel   : Layanan -> DeepClean -> DeepCleanPremium
// - Multiple     : Unyellowing implements BisaExpress, Bergaransi
// - Hybrid       : DeepCleanPremium extends DeepClean (yang sudah
//                  implements BisaExpress) + implements Bergaransi
// - @Override, super(...), super.method(), instanceof & casting
//
// Fitur baru: layanan Deep Clean Premium, opsi EXPRESS untuk
// layanan tertentu, dan garansi tercetak di struk.
// Fitur pertemuan 5-8 tetap dipertahankan.
// ===============================================================
public class KasirLaundry {

    // Tipe array = superclass, isi = object subclass
    static Layanan[] daftarLayanan = {
        new CuciBiasa(1),
        new DeepClean(2),
        new Unyellowing(3),
        new Repaint(4),
        new DeepCleanPremium(5)   // object dari subclass level 2
    };

    static Transaksi[] riwayat = new Transaksi[100];
    static int jumlahTransaksi = 0;

    static Pelanggan[] dataPelanggan = new Pelanggan[100];
    static int jumlahPelanggan = 0;
    static int jumlahMember = 0;

    // ===========================================================
    // 1. CALLING SEQUENCE: main hanya memanggil jalankanAplikasi()
    // ===========================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // variabel referensi sc ada di frame main
        jalankanAplikasi(sc);                  // frame baru dibuat di atas frame main
        sc.close();
    }                                          // frame main dihapus, program selesai

    static void jalankanAplikasi(Scanner sc) {
        int menu;
        do {
            tampilkanMenu();
            menu = inputInt(sc, "Pilih menu (1-6): ");
            prosesMenu(sc, menu);
        } while (menu != 6);
    }

    static void tampilkanMenu() {
        System.out.println("\n===== KASIR LAUNDRY SEPATU =====");
        System.out.println("1. Transaksi Baru");
        System.out.println("2. Lihat Daftar Harga");
        System.out.println("3. Riwayat Transaksi");
        System.out.println("4. Update Status Cucian");
        System.out.println("5. Daftar Pelanggan");
        System.out.println("6. Keluar");
        System.out.println("================================");
    }

    static void prosesMenu(Scanner sc, int menu) {
        switch (menu) {
            case 1: buatTransaksi(sc); break;
            case 2: tampilkanDaftarHarga(); break;
            case 3: tampilkanRiwayat(); break;
            case 4: updateStatus(sc); break;
            case 5: tampilkanPelanggan(); break;
            case 6: System.out.println("Program selesai. Terima kasih!"); break;
            default: System.out.println("Menu tidak valid!");
        }
    }

    // ===========================================================
    // Input
    // ===========================================================
    static String inputString(Scanner sc, String pesan) {
        System.out.print(pesan);
        return sc.nextLine();
    }

    static int inputInt(Scanner sc, String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Harus angka, coba lagi.");
            }
        }
    }

    // ===========================================================
    // 2. SIMPLE VARIABLES
    // total adalah SALINAN nilai dari pemanggil.
    // total diubah di sini pun, variabel di buatTransaksi() tetap.
    // ===========================================================
    static int hitungPoin(int total) {
        int poin = total / Member.RUPIAH_PER_POIN;  // poin = variabel lokal di frame ini
        total = 0;                                   // tidak berpengaruh ke pemanggil
        return poin;                                 // hanya nilai poin yang dikembalikan
    }

    // ===========================================================
    // 3. REFERENCE VARIABLES
    // member menunjuk ke object yang SAMA dengan yang ada di
    // dataPelanggan[] dan di object Transaksi.
    // ===========================================================
    static void berikanPoin(Member member, int poin) {
        member.tambahPoin(poin);   // mengubah object di heap -> terlihat di mana-mana
    }

    // ===========================================================
    // Data pelanggan
    // ===========================================================
    static Pelanggan cariPelanggan(String noHp) {
        for (int i = 0; i < jumlahPelanggan; i++) {
            if (dataPelanggan[i].getNoHp().equals(noHp)) {
                return dataPelanggan[i];   // mengembalikan REFERENSI, bukan salinan object
            }
        }
        return null;
    }

    static Pelanggan inputPelanggan(Scanner sc) {
        String noHp = inputString(sc, "No. HP         : ").trim();
        Pelanggan lama = cariPelanggan(noHp);
        if (lama != null) {
            System.out.println("Pelanggan lama ditemukan: " + lama.getLabel());
            return lama;
        }

        // Pelanggan baru: cek dulu format No. HP lewat object sementara
        Pelanggan cek = new Pelanggan();
        while (!cek.setNoHp(noHp)) {
            System.out.println("No. HP harus angka 10-13 digit dan diawali 08!");
            noHp = inputString(sc, "No. HP         : ").trim();
            lama = cariPelanggan(noHp);
            if (lama != null) {
                System.out.println("Pelanggan lama ditemukan: " + lama.getLabel());
                return lama;
            }
        }
        // object 'cek' tidak dipakai lagi -> nanti dihapus Garbage Collector

        String nama = inputString(sc, "Nama pelanggan : ");
        while (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            nama = inputString(sc, "Nama pelanggan : ");
        }

        boolean daftarMember = inputString(sc, "Daftar member? (y/n): ").equalsIgnoreCase("y");
        Pelanggan baru;
        if (daftarMember) {
            jumlahMember++;
            baru = new Member(nama, noHp, String.format("M%03d", jumlahMember));
        } else {
            baru = new Pelanggan(nama, noHp);
        }

        if (jumlahPelanggan < dataPelanggan.length) {
            dataPelanggan[jumlahPelanggan++] = baru;   // simpan referensinya
        }
        return baru;
    }

    static void tampilkanDaftarHarga() {
        System.out.println("\n========== DAFTAR LAYANAN ==========");
        for (Layanan l : daftarLayanan) {
            l.tampilkanInfo();   // getKeterangan() versi subclass ikut terpanggil
        }
        System.out.println("====================================");
    }

    // ===========================================================
    // Transaksi
    // ===========================================================
    static void buatTransaksi(Scanner sc) {
        System.out.println("\n===== TRANSAKSI BARU =====");
        Pelanggan pelanggan = inputPelanggan(sc);

        tampilkanDaftarHarga();
        int kode = inputInt(sc, "Pilih layanan (1-" + daftarLayanan.length + "): ");
        while (kode < 1 || kode > daftarLayanan.length) {
            kode = inputInt(sc, "Kode tidak valid, pilih lagi: ");
        }

        Transaksi transaksi = new Transaksi(
                String.format("LS-%03d", jumlahTransaksi + 1), pelanggan, daftarLayanan[kode - 1]);

        while (!transaksi.setJumlah(inputInt(sc, "Jumlah pasang sepatu: "))) {
            System.out.println("Jumlah harus 1-" + Transaksi.getMaksPasang() + " pasang!");
        }

        // Opsi express (hanya layanan yang implements BisaExpress)
        Layanan dipilih = daftarLayanan[kode - 1];
        if (dipilih instanceof BisaExpress) {
            BisaExpress ex = (BisaExpress) dipilih;   // referensi bertipe interface
            System.out.println("Express: selesai " + ex.getEstimasiExpress() + " hari, tambah Rp "
                    + ex.biayaExpress(transaksi.getJumlah()));
            if (inputString(sc, "Pakai express? (y/n): ").equalsIgnoreCase("y")) {
                transaksi.setExpress(true);
            }
        }

        // Tukar poin (khusus member)
        if (pelanggan instanceof Member) {
            Member member = (Member) pelanggan;   // referensi baru, object tetap sama
            if (member.getPoin() > 0) {
                System.out.println("Poin kamu: " + member.getPoin()
                        + " (1 poin = Rp " + Member.NILAI_POIN + ")");
                int pakai = inputInt(sc, "Pakai berapa poin? (0 = tidak): ");
                int maksPoin = (transaksi.hitungSubtotal() - transaksi.hitungPotongan()) / Member.NILAI_POIN;
                pakai = Math.min(pakai, maksPoin);
                if (pakai > 0 && member.pakaiPoin(pakai)) {
                    transaksi.setPotonganPoin(pakai * Member.NILAI_POIN);
                }
            }
        }

        int total = transaksi.hitungTotal();
        System.out.println("\nTotal yang harus dibayar: Rp " + total);

        String lanjut = inputString(sc, "Lanjut bayar? (y/n): ");
        if (!lanjut.equalsIgnoreCase("y")) {
            // Poin yang sudah dipakai dikembalikan
            if (pelanggan instanceof Member && transaksi.getPotonganPoin() > 0) {
                berikanPoin((Member) pelanggan, transaksi.getPotonganPoin() / Member.NILAI_POIN);
            }
            System.out.println("Transaksi dibatalkan.");
            return;   // object transaksi tidak disimpan -> menjadi sampah (Garbage Collector)
        }

        while (!transaksi.setBayar(inputInt(sc, "Uang dibayar: Rp "))) {
            System.out.println("Uang kurang! Minimal Rp " + transaksi.hitungTotal());
        }

        if (pelanggan instanceof Member) {
            int poinBaru = hitungPoin(total);         // simple variable: total disalin
            berikanPoin((Member) pelanggan, poinBaru); // reference variable: object diubah
            System.out.println("Dapat " + poinBaru + " poin baru! (total di variabel ini masih Rp " + total + ")");
        }

        transaksi.tampilkanStruk();

        if (jumlahTransaksi < riwayat.length) {
            riwayat[jumlahTransaksi++] = transaksi;
        }
    }

    static Transaksi cariNota(String nomorNota) {
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (riwayat[i].getNomorNota().equalsIgnoreCase(nomorNota)) {
                return riwayat[i];
            }
        }
        return null;
    }

    static void updateStatus(Scanner sc) {
        Transaksi t = cariNota(inputString(sc, "\nNomor nota (contoh LS-001): ").trim());
        if (t == null) {
            System.out.println("Nota tidak ditemukan.");
        } else if (t.majukanStatus()) {
            System.out.println("Status " + t.getNomorNota() + " sekarang: " + t.getStatus());
        } else {
            System.out.println("Sepatu sudah diambil, status tidak bisa diubah lagi.");
        }
    }

    static void tampilkanRiwayat() {
        System.out.println("\n========== RIWAYAT TRANSAKSI ==========");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        int pendapatan = 0;
        for (int i = 0; i < jumlahTransaksi; i++) {
            riwayat[i].tampilkanRingkas();
            pendapatan += riwayat[i].hitungTotal();
        }
        System.out.println("---------------------------------------");
        System.out.println("Total pendapatan: Rp " + pendapatan);
    }

    static void tampilkanPelanggan() {
        System.out.println("\n========== DAFTAR PELANGGAN ==========");
        if (jumlahPelanggan == 0) {
            System.out.println("Belum ada pelanggan.");
            return;
        }
        for (int i = 0; i < jumlahPelanggan; i++) {
            Pelanggan p = dataPelanggan[i];
            String info = p.getLabel() + " - " + p.getNoHp();
            if (p instanceof Member) {
                info += " - " + ((Member) p).getPoin() + " poin";
            }
            System.out.println((i + 1) + ". " + info);
        }
    }
}
