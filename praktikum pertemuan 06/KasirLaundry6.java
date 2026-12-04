import java.util.Scanner;

// ==============================================
// Program Utama (menu dan input saja)
// ==============================================
public class KasirLaundry6 {

    // Daftar layanan (diisi di main)
    static Layanan6[] daftarLayanan = new Layanan6[4];

    static void isiDaftarLayanan() {
        // Membuat object Layanan6 langsung lewat constructor
        daftarLayanan[0] = new Layanan6(1, "Cuci Biasa", 25000);
        daftarLayanan[1] = new Layanan6(2, "Deep Clean", 45000);
        daftarLayanan[2] = new Layanan6(3, "Unyellowing", 60000);
        daftarLayanan[3] = new Layanan6(4, "Repaint", 100000);
    }

    static void tampilkanDaftarHarga() {
        System.out.println("\n===== DAFTAR LAYANAN =====");
        for (Layanan6 l : daftarLayanan) {
            System.out.printf("%d. %-12s: Rp %d%n", l.getKode(), l.getNama(), l.getHarga());
        }
    }

    static String inputString(Scanner sc, String pesan) {
        System.out.print(pesan);
        return sc.nextLine();
    }

    static int inputInt(Scanner sc, String pesan) {
        System.out.print(pesan);
        int angka = sc.nextInt();
        sc.nextLine();
        return angka;
    }

    static void buatTransaksi(Scanner sc) {
        System.out.println("\n===== TRANSAKSI BARU =====");

        String nama = inputString(sc, "Nama pelanggan : ");
        boolean member = inputString(sc, "Member? (y/n)  : ").equalsIgnoreCase("y");

        // Constructor Pelanggan6
        Pelanggan6 pelanggan = new Pelanggan6(nama, member);

        tampilkanDaftarHarga();
        int kode = inputInt(sc, "Pilih layanan (1-4): ");
        int jumlah = inputInt(sc, "Jumlah pasang    : ");

        Layanan6 layanan = null;
        if (kode >= 1 && kode <= 4) {
            layanan = daftarLayanan[kode - 1];
        }

        // Constructor Transaksi6
        Transaksi6 transaksi = new Transaksi6(pelanggan, layanan, jumlah);

        if (!transaksi.isValid()) {
            System.out.println("Input tidak valid! Transaksi6 dibatalkan.");
            return;
        }

        int total = transaksi.hitungTotal();
        System.out.println("\nTotal yang harus dibayar: Rp " + total);
        transaksi.setBayar(inputInt(sc, "Uang dibayar: Rp "));

        // Ambil data pakai getter
        if (transaksi.getBayar() < total) {
            System.out.println("Uang kurang Rp " + (total - transaksi.getBayar()) + ". Transaksi6 dibatalkan.");
            return;
        }

        transaksi.tampilkanStruk();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;

        isiDaftarLayanan();

        do {
            System.out.println("\n===== KASIR LAUNDRY SEPATU =====");
            System.out.println("1. Transaksi6 Baru");
            System.out.println("2. Lihat Daftar Harga");
            System.out.println("3. Keluar");
            menu = inputInt(sc, "Pilih menu (1-3): ");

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
