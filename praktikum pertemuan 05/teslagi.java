import java.util.Scanner;

public class teslagi {

    static final int HARGA_CUCI_BIASA = 25000;
    static final int HARGA_DEEP_CLEAN = 45000;
    static final int HARGA_UNYELLOWING = 60000;
    static final int HARGA_REPAINT = 100000;

    static void tampilkanDaftarHarga() {
        System.out.println("\n===== DAFTAR LAYANAN =====");
        System.out.println("1. Cuci Biasa  : Rp " + HARGA_CUCI_BIASA);
        System.out.println("2. Deep Clean  : Rp " + HARGA_DEEP_CLEAN);
        System.out.println("3. Unyellowing : Rp " + HARGA_UNYELLOWING);
        System.out.println("4. Repaint     : Rp " + HARGA_REPAINT);
    }

    static String getNamaLayanan(int kode) {
        switch (kode) {
            case 1: return "Cuci Biasa";
            case 2: return "Deep Clean";
            case 3: return "Unyellowing";
            default: return "Repaint";
        }
    }

    static int getHargaLayanan(int kode) {
        switch (kode) {
            case 1: return HARGA_CUCI_BIASA;
            case 2: return HARGA_DEEP_CLEAN;
            case 3: return HARGA_UNYELLOWING;
            default: return HARGA_REPAINT;
        }
    }

    static double tentukanDiskon(int jumlah, boolean isMember) {
        double diskon = 0;
        if (jumlah >= 3) {
            diskon = 0.10;
        }
        if (isMember) {
            diskon = diskon + 0.05;
        }
        return diskon;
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
        boolean isMember = inputString(sc, "Member? (y/n)  : ").equalsIgnoreCase("y");

        tampilkanDaftarHarga();
        int kode = inputInt(sc, "Pilih layanan (1-4): ");
        int jumlah = inputInt(sc, "Jumlah pasang    : ");

        if (kode < 1 || kode > 4 || jumlah <= 0) {
            System.out.println("Input tidak valid! Transaksi dibatalkan.");
            return;
        }

        int harga = getHargaLayanan(kode);
        int subtotal = harga * jumlah;
        double diskon = tentukanDiskon(jumlah, isMember);
        int total = (int) (subtotal - subtotal * diskon);

        System.out.println("\nTotal yang harus dibayar: Rp " + total);
        int bayar = inputInt(sc, "Uang dibayar: Rp ");

        if (bayar < total) {
            System.out.println("Uang kurang Rp " + (total - bayar) + ". Transaksi dibatalkan.");
            return;
        }

        System.out.println("\n========== STRUK ==========");
        System.out.println("Pelanggan : " + nama + (isMember ? " (Member)" : ""));
        System.out.println("Layanan   : " + getNamaLayanan(kode));
        System.out.println("Harga     : Rp " + harga + " x " + jumlah);
        System.out.println("Subtotal  : Rp " + subtotal);
        System.out.println("Diskon    : " + (int) (diskon * 100) + "%");
        System.out.println("TOTAL     : Rp " + total);
        System.out.println("Bayar     : Rp " + bayar);
        System.out.println("Kembalian : Rp " + (bayar - total));
        System.out.println("===== Terima kasih! =====\n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n===== KASIR LAUNDRY SEPATU =====");
            System.out.println("1. transaksi baru ");
            System.out.println("2. Lihat daftar harga");
            System.out.println("3. keluar ");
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
