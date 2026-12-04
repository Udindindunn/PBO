/**
 * 4a. A Typical Calling Sequence
 *
 * Studi kasus: pesanan di kedai kopi.
 * main() -> prosesPesanan() -> siapkanMinuman() dan cetakStruk()
 * cetakStruk() -> hitungTotal()
 *
 * Setiap method yang dipanggil membuat call frame baru di stack.
 * Frame dibuang (pop) saat method selesai, urutannya LIFO
 * (yang dipanggil paling akhir, selesai paling dulu).
 */
public class Kasuscallingsequence {

    // Frame paling atas di stack saat dipanggil dari cetakStruk()
    static void hitungTotal() {
        System.out.println("      Masuk  hitungTotal()");
        System.out.println("      Total = 2 x 25000 = 50000");
        System.out.println("      Keluar hitungTotal()");
    }

    static void siapkanMinuman() {
        System.out.println("   Masuk  siapkanMinuman()");
        System.out.println("   Membuat 2 gelas kopi...");
        System.out.println("   Keluar siapkanMinuman()");
    }

    static void cetakStruk() {
        System.out.println("   Masuk  cetakStruk()");
        hitungTotal(); // frame hitungTotal() di-push di atas frame cetakStruk()
        System.out.println("   Struk dicetak");
        System.out.println("   Keluar cetakStruk()");
    }

    static void prosesPesanan() {
        System.out.println(" Masuk  prosesPesanan()");
        siapkanMinuman(); // push frame siapkanMinuman(), pop saat selesai
        cetakStruk();     // lalu push frame cetakStruk(), pop saat selesai
        System.out.println(" Keluar prosesPesanan()");
    }

    // Frame main() berada paling dasar di stack
    public static void main(String[] args) {
        System.out.println("Masuk  main()");
        prosesPesanan(); // push frame prosesPesanan()
        System.out.println("Keluar main()");
    }
}