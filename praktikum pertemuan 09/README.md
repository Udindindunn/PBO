# 👟 Pertemuan 9: Project Laundry Sepatu (Implementasi Materi 1–9)

Project individu PBO yang dikembangkan bertahap dari pertemuan 2 sampai 9.
Semua materi diterapkan dalam satu project ini.

**Pangga Raya Kencana (20250801059)**, Pemrograman Berorientasi Objek (CR001), Universitas Esa Unggul

## 📂 Struktur File

```text
praktikum pertemuan 9/
├── KasirLaundry.java      # program utama (main + menu)
├── Pelanggan.java         # superclass pelanggan
├── Member.java            # subclass Pelanggan (punya poin)
├── Layanan.java           # superclass layanan
├── CuciBiasa.java         # subclass Layanan
├── DeepClean.java         # subclass Layanan
├── DeepCleanPremium.java  # subclass DeepClean (multilevel)
├── Unyellowing.java       # subclass Layanan
├── Repaint.java           # subclass Layanan
├── BisaExpress.java       # interface
├── Bergaransi.java        # interface
└── Transaksi.java         # data & perhitungan transaksi
```

## 📚 Materi yang Diterapkan

| Pertemuan | Materi | Penerapan di project |
|---|---|---|
| 2 | Tipe data, variabel, method, ekspresi | Konstanta harga & diskon, `hitungSubtotal()`, `hitungTotal()` |
| 3 | Control statement | `switch` menu utama, `if-else` validasi & diskon |
| 4 | Function & parameter | `inputInt(sc, pesan)`, `inputString()`, `hitungPoin(int total)` |
| 5 | Encapsulation | Atribut `private` + getter/setter + constructor di semua class |
| 6 | Encapsulation lanjutan | Validasi di setter (`setNoHp`, `setJumlah`, `setBayar`), status cucian berurutan |
| 7 | Memory management | Calling sequence `main()` → `jalankanAplikasi()` → `prosesMenu()`; simple vs reference variable (`hitungPoin` vs `berikanPoin`) |
| 8–9 | Inheritance | Single, hierarchical, multilevel, multiple (interface), hybrid, `@Override`, `super` |

### Struktur Inheritance

```text
Pelanggan ── Member                                        (single)

Layanan ─┬─ CuciBiasa         implements BisaExpress
         ├─ DeepClean         implements BisaExpress
         │     └─ DeepCleanPremium   implements Bergaransi  (multilevel + hybrid)
         ├─ Unyellowing       implements BisaExpress, Bergaransi  (multiple)
         └─ Repaint           implements Bergaransi
         (hierarchical)
```

## ✨ Fitur

1. Transaksi baru dengan nomor nota otomatis (LS-001, LS-002, ...)
2. Pelanggan lama dikenali dari no. HP
3. Member dapat diskon 5% dan poin (Rp 10.000 = 1 poin, 1 poin = Rp 1.000)
4. Diskon 10% untuk ≥ 3 pasang
5. Aturan harga berbeda tiap layanan:
   - Cuci Biasa: tiap 5 pasang gratis 1
   - Unyellowing: pasang ke-2 dst diskon 20%
   - Repaint: + biaya cat Rp 15.000
   - Deep Clean Premium: + parfum & water repellent
6. Opsi express & garansi (sesuai interface yang di-implement)
7. Riwayat transaksi + total pendapatan
8. Update status cucian (DITERIMA → DICUCI → SELESAI → DIAMBIL)
9. Daftar pelanggan & poin member
10. Input yang salah diminta ulang

## ▶️ Cara Menjalankan

Buka `KasirLaundry.java` di VS Code lalu klik **Run**, atau lewat terminal di folder ini:

```bash
javac *.java
java KasirLaundry
```
