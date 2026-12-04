import java.util.Scanner;

// ==========================================================
// PROJEK: Sistem Kasir dan Pengelolaan Jasa Laundry Sepatu
// ==========================================================
// Pertemuan 2: Tipe Data, Variabel, Method, Ekspresi
// Pertemuan 3: Control Statement (if-else, switch)
// Pertemuan 4: Function dan Parameter
// ==========================================================

public class SistemLaundrySepatu {

    // ==========================================================
    // PERTEMUAN 2: Tipe Data & Variabel
    // Konstanta harga layanan (per pasang sepatu)
    // ==========================================================
    static final int HARGA_CUCI_BIASA = 25000;
    static final int HARGA_DEEP_CLEAN = 45000;
    static final int HARGA_UNYELLOWING = 60000;
    static final int HARGA_REPAINT = 100000;

    static final double DISKON_BANYAK = 0.10;  // 10% kalau >= 3 pasang
    static final double DISKON_MEMBER = 0.05;  // 5% tambahan untuk member
    static final int MIN_PASANG_DISKON = 3;

    // ==========================================================
    // PERTEMUAN 4: Function dan Parameter
    // ==========================================================

    // Function input teks (parameter: pesan yang ditampilkan)
    static String inputString(Scanner sc, String pesan) {
        System.out.print(pesan);
        return sc.nextLine();
    }

    // Function input angka bulat
    static int inputInt(Scanner sc, String pesan) {
        System.out.print(pesan);
        int angka = sc.nextInt();
        sc.nextLine(); // bersihkan sisa enter di buffer
        return angka;
    }

    // Function menampilkan daftar harga
    static void tampilkanDaftarHarga() {
        System.out.println("\n========== DAFTAR LAYANAN ==========");
        System.out.println("1. Cuci Biasa      : Rp " + HARGA_CUCI_BIASA);
        System.out.println("2. Deep Clean      : Rp " + HARGA_DEEP_CLEAN);
        System.out.println("3. Unyellowing     : Rp " + HARGA_UNYELLOWING);
        System.out.println("4. Repaint         : Rp " + HARGA_REPAINT);
        System.out.println("====================================");
    }

    // PERTEMUAN 3 (switch) + PERTEMUAN 4 (function return value)
    // Mengambil nama layanan berdasarkan kode
    static String getNamaLayanan(int kode) {
        switch (kode) {
            case 1: return "Cuci Biasa";
            case 2: return "Deep Clean";
            case 3: return "Unyellowing";
            case 4: return "Repaint";
            default: return "Tidak valid";
        }
    }

    // Mengambil harga layanan berdasarkan kode
    static int getHargaLayanan(int kode) {
        switch (kode) {
            case 1: return HARGA_CUCI_BIASA;
            case 2: return HARGA_DEEP_CLEAN;
            case 3: return HARGA_UNYELLOWING;
            case 4: return HARGA_REPAINT;
            default: return 0;
        }
    }

    // PERTEMUAN 2 (ekspresi aritmatika) dalam bentuk function
    static int hitungSubtotal(int harga, int jumlahPasang) {
        return harga * jumlahPasang;
    }

    // PERTEMUAN 3 (if-else): menentukan persentase diskon
    static double tentukanDiskon(int jumlahPasang, boolean isMember) {
        double diskon = 0;

        if (jumlahPasang >= MIN_PASANG_DISKON) {
            diskon = DISKON_BANYAK;
        }

        if (isMember) {
            diskon = diskon + DISKON_MEMBER;
        }

        return diskon;
    }

    // Menghitung nominal potongan
    static double hitungPotongan(int subtotal, double persenDiskon) {
        return subtotal * persenDiskon;
    }

    // Menghitung total akhir yang harus dibayar
    static double hitungTotal(int subtotal, double potongan) {
        return subtotal - potongan;
    }

    // Menampilkan struk pembayaran
    static void tampilkanStruk(String namaPelanggan, boolean isMember,
                               String layanan, int hargaSatuan, int jumlahPasang,
                               int subtotal, double persenDiskon, double potongan,
                               double total, double bayar, double kembalian) {
        System.out.println("\n======================================");
        System.out.println("       LAUNDRY SEPATU - STRUK");
        System.out.println("======================================");
        System.out.println("Pelanggan   : " + namaPelanggan + (isMember ? " (Member)" : ""));
        System.out.println("Layanan     : " + layanan);
        System.out.println("Harga       : Rp " + hargaSatuan + " x " + jumlahPasang + " pasang");
        System.out.println("--------------------------------------");
        System.out.println("Subtotal    : Rp " + subtotal);
        System.out.println("Diskon      : " + (int) (persenDiskon * 100) + "% (- Rp " + (int) potongan + ")");
        System.out.println("TOTAL       : Rp " + (int) total);
        System.out.println("Bayar       : Rp " + (int) bayar);
        System.out.println("Kembalian   : Rp " + (int) kembalian);
        System.out.println("======================================");
        System.out.println("      Terima kasih sudah mencuci!");
        System.out.println("======================================\n");
    }

    // Proses satu transaksi kasir dari awal sampai struk
    static void buatTransaksi(Scanner sc) {
        System.out.println("\n===== TRANSAKSI BARU =====");

        String nama = inputString(sc, "Nama pelanggan : ");
        String jawabMember = inputString(sc, "Member? (y/n)    : ");
        boolean isMember = jawabMember.equalsIgnoreCase("y");

        tampilkanDaftarHarga();
        int kode = inputInt(sc, "Pilih layanan (1-4): ");

        // PERTEMUAN 3: validasi pakai if-else
        if (kode < 1 || kode > 4) {
            System.out.println("Kode layanan tidak valid! Transaksi dibatalkan.");
            return;
        }

        int jumlah = inputInt(sc, "Jumlah pasang sepatu: ");
        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0! Transaksi dibatalkan.");
            return;
        }

        // Hitung memakai function-function di atas
        String layanan = getNamaLayanan(kode);
        int hargaSatuan = getHargaLayanan(kode);
        int subtotal = hitungSubtotal(hargaSatuan, jumlah);
        double persenDiskon = tentukanDiskon(jumlah, isMember);
        double potongan = hitungPotongan(subtotal, persenDiskon);
        double total = hitungTotal(subtotal, potongan);

        System.out.println("\nTotal yang harus dibayar: Rp " + (int) total);
        int bayar = inputInt(sc, "Uang dibayar: Rp ");

        if (bayar < total) {
            System.out.println("Uang kurang Rp " + (int) (total - bayar) + ". Transaksi dibatalkan.");
            return;
        }

        double kembalian = bayar - total;
        tampilkanStruk(nama, isMember, layanan, hargaSatuan, jumlah,
                subtotal, persenDiskon, potongan, total, bayar, kembalian);
    }

    // ==========================================================
    // MAIN
    // ==========================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n===== KASIR LAUNDRY SEPATU =====");
            System.out.println("1. Transaksi Baru");
            System.out.println("2. Lihat Daftar Harga");
            System.out.println("3. Keluar");
            System.out.println("================================");
            menu = inputInt(sc, "Pilih menu (1-3): ");

            // PERTEMUAN 3: switch untuk menu utama
            switch (menu) {
                case 1:
                    buatTransaksi(sc);
                    break;
                case 2:
                    tampilkanDaftarHarga();
                    break;
                case 3:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 3);

        sc.close();
    }
}
