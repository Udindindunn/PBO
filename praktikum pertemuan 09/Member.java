// ===========================================================
// Member extends Pelanggan (dari pertemuan 6)
// PERTEMUAN 7: Member sekarang punya POIN.
// Poin disimpan di dalam object (di HEAP), jadi perubahan poin
// lewat variabel referensi mana pun akan terlihat di semua
// tempat yang menunjuk ke object yang sama.
// ===========================================================
public class Member extends Pelanggan {
    public static final int RUPIAH_PER_POIN = 10000;   // tiap Rp 10.000 dapat 1 poin
    public static final int NILAI_POIN = 1000;         // 1 poin = potongan Rp 1.000

    private String idMember;
    private int poin;

    public Member(String nama, String noHp, String idMember) {
        super(nama, noHp);
        this.idMember = idMember;
        this.poin = 0;
    }

    public String getIdMember() { return idMember; }
    public int getPoin() { return poin; }

    public void tambahPoin(int jumlahPoin) {
        if (jumlahPoin > 0) {
            poin += jumlahPoin;
        }
    }

    public boolean pakaiPoin(int jumlahPoin) {
        if (jumlahPoin < 0 || jumlahPoin > poin) {
            return false;
        }
        poin -= jumlahPoin;
        return true;
    }

    @Override
    public double getDiskonTambahan() {
        return 0.05;
    }

    @Override
    public String getLabel() {
        return super.getLabel() + " (Member " + idMember + ")";
    }
}
