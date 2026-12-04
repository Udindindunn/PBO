// ===========================================================
// PERTEMUAN 6: Encapsulation Lanjutan
// Setter sekarang punya VALIDASI. Data yang salah ditolak,
// sehingga isi object selalu sesuai aturan.
// Class ini juga jadi SUPERCLASS untuk class Member.
// ===========================================================
public class Pelanggan {
    private String nama;
    private String noHp;

    public Pelanggan() {
        this.nama = "Tanpa Nama";
        this.noHp = "-";
    }

    public Pelanggan(String nama, String noHp) {
        this();            // isi nilai default dulu
        setNama(nama);     // lalu pakai setter supaya ikut divalidasi
        setNoHp(noHp);
    }

    // Setter dengan validasi: return true kalau data diterima
    public boolean setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            return false;
        }
        this.nama = nama.trim();
        return true;
    }

    public boolean setNoHp(String noHp) {
        // hanya angka, panjang 10-13 digit, diawali 08
        if (noHp == null || !noHp.matches("08[0-9]{8,11}")) {
            return false;
        }
        this.noHp = noHp;
        return true;
    }

    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }

    // Pelanggan biasa tidak dapat diskon tambahan.
    // Method ini nanti di-override oleh class Member.
    public double getDiskonTambahan() {
        return 0;
    }

    public String getLabel() {
        return nama;
    }
}
