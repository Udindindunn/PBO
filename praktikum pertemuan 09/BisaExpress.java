// ===========================================================
// PERTEMUAN 9: Interface
// Kontrak untuk layanan yang bisa dikerjakan kilat (express).
// Class yang implements interface ini WAJIB mengisi method-nya.
// ===========================================================
public interface BisaExpress {
    int biayaExpress(int jumlah);   // biaya tambahan express
    int getEstimasiExpress();       // lama pengerjaan kalau express
}
