/**
 * 4b. Call Frames - Simple Variables
 *
 * Studi kasus: menghitung harga setelah diskon.
 *
 * Variabel sederhana (double) disimpan langsung di dalam call frame.
 * Saat method dipanggil, nilai argumen DISALIN ke parameter di frame baru,
 * jadi perubahan di dalam method tidak mengubah variabel milik main().
 */
public class Kasussimplevariables {

    // Frame hitungHargaAkhir(): berisi harga, diskonPersen (salinan), dan potongan (lokal)
    static double hitungHargaAkhir(double harga, double diskonPersen) {
        double potongan;                    // variabel lokal, hilang saat frame di-pop
        potongan = harga * diskonPersen / 100;
        harga = harga - potongan;           // yang berubah hanya salinan 'harga' di frame ini
        return harga;                       // nilai dikembalikan ke main()
    }

    // Frame main(): berisi hargaAwal, diskon, dan hargaAkhir
    public static void main(String[] args) {
        double hargaAwal = 200000;
        double diskon = 10;
        double hargaAkhir;

        // nilai hargaAwal dan diskon DISALIN ke parameter di frame hitungHargaAkhir()
        hargaAkhir = hitungHargaAkhir(hargaAwal, diskon);

        System.out.println("Harga awal  : " + hargaAwal);  // tetap 200000.0
        System.out.println("Diskon      : " + diskon + "%");
        System.out.println("Harga akhir : " + hargaAkhir); // 180000.0
    }
}