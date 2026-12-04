/**
 * 4c. Call Frames - Reference Variables
 *
 * Studi kasus: data mahasiswa (nama dan nilai).
 *
 * Variabel referensi di dalam call frame hanya menyimpan ALAMAT objek.
 * Objeknya sendiri ada di heap. Saat dikirim ke method, yang disalin adalah
 * alamatnya, jadi caller dan callee menunjuk ke objek yang sama.
 */
public class Kasusreferencevariables {

    // Class sederhana untuk objek di heap
    static class Mahasiswa {
        String nama;
        int nilai;

        Mahasiswa(String nama, int nilai) {
            this.nama = nama;
            this.nilai = nilai;
        }
    }

    // Parameter m = salinan alamat objek milik main(), menunjuk objek yang SAMA
    static void tambahNilai(Mahasiswa m, int tambahan) {
        m.nilai = m.nilai + tambahan; // mengubah objek di heap, terlihat oleh main()
    }

    // Di sini m diganti ke objek baru, tapi yang diganti cuma salinan alamat di frame ini
    static void gantiMahasiswa(Mahasiswa m) {
        m = new Mahasiswa("Orang Lain", 0); // main() tidak terpengaruh
        System.out.println("Di dalam gantiMahasiswa(): " + m.nama + ", nilai " + m.nilai);
    }

    // Frame main(): variabel mhs berisi alamat objek di heap, bukan objeknya
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Budi", 70); // objek dibuat di heap
        System.out.println("Awal                      : " + mhs.nama + ", nilai " + mhs.nilai);

        tambahNilai(mhs, 15); // alamat mhs disalin ke parameter m
        System.out.println("Setelah tambahNilai(15)   : " + mhs.nama + ", nilai " + mhs.nilai);

        gantiMahasiswa(mhs);  // reassign di dalam method tidak mengubah mhs
        System.out.println("Setelah gantiMahasiswa()  : " + mhs.nama + ", nilai " + mhs.nilai);
    }
}