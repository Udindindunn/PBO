# 🐾 Pertemuan 10: Program Kemampuan Hewan (Polymorphism)

Program Java sederhana untuk menerapkan inheritance, method overriding, dan polymorphism.

**Pangga Raya Kencana (20250801059)**, Pemrograman Berorientasi Objek (CR001), Universitas Esa Unggul

## 📂 Struktur File

```text
praktikum_pertemuan_10/
├── Main.java     # program utama
├── Hewan.java    # superclass
├── Burung.java   # subclass Hewan
├── Ikan.java     # subclass Hewan
└── Kucing.java   # subclass Hewan
```

## 📚 Konsep yang Diterapkan

| Konsep | Penerapan |
|---|---|
| Hierarchical inheritance | `Burung`, `Ikan`, dan `Kucing` extends `Hewan` |
| Method overriding | `kemampuanKhusus()` dengan `@Override` di tiap subclass |
| Polymorphism | Referensi bertipe `Hewan`, objeknya `Burung`, `Ikan`, `Kucing` |
| `private` | Atribut `nama` |
| `protected` | Atribut `info`, dipakai di subclass |
| `public` | Class, `getNama()`, `kemampuanKhusus()` |

### Struktur Inheritance

```text
Hewan ─┬─ Burung
       ├─ Ikan
       └─ Kucing
```

## ▶️ Cara Menjalankan

Buka terminal di folder `praktikum_pertemuan_10`:

```bash
javac *.java
java Main
```

## 🖥️ Output

```text
=== KEMAMPUAN KHUSUS HEWAN ===
Burung dapat terbang.
Ikan dapat berenang.
Kucing dapat berjalan.
```
