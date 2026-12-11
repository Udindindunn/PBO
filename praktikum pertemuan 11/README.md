# Pertemuan 11: Latihan Exception Handling

**Pangga Raya Kencana (20250801059)**, Pemrograman Berorientasi Objek (CR001), Universitas Esa Unggul

## Struktur File

```text
praktikum pertemuan 11/
├── Soal1.java   # tebak output (try/catch/finally)
├── Soal3.java   # debugging validasi umur
├── Soal4.java   # throw dan throws (tarikSaldo)
├── Soal5.java   # praktik ngoding pembagian
└── README.md
```

## Soal 1: Tebak Output

Output:

```text
A
C
D
E
```

Penjelasan: `angka[3]` di luar batas array (indeks 0 sampai 2), jadi muncul `ArrayIndexOutOfBoundsException`. Baris `B` tidak dicetak karena program langsung loncat ke `catch`. Setelah itu `finally` selalu jalan (`D`), lalu program lanjut ke baris setelah blok try (`E`).

## Soal 2: Identifikasi Exception

| Kasus | Exception |
|---|---|
| Pembagian dengan nol (`10 / 0`) | `ArithmeticException` |
| Memanggil method pada `null` | `NullPointerException` |
| `Integer.parseInt("abc")` | `NumberFormatException` |
| Mengakses indeks array yang tidak ada | `ArrayIndexOutOfBoundsException` |

## Soal 3: Debugging

Ada dua bug:

1. **Urutan catch salah.** `catch (Exception e)` ada di atas `catch (InputMismatchException e)`. `Exception` adalah parent, jadi sudah menangkap semuanya dan catch di bawahnya tidak pernah tercapai, sehingga compile error. Perbaikan: taruh exception yang lebih spesifik lebih dulu.
2. **Input salah tidak dibuang.** Saat `nextInt()` gagal, input yang salah tetap ada di Scanner sehingga loop berulang terus tanpa henti. Perbaikan: panggil `sc.next()` di dalam catch untuk membuangnya.

Kode perbaikan ada di `Soal3.java`.

## Soal 4: throw dan throws

`tarikSaldo()` melempar `Exception` dengan `throw` kalau jumlah tidak positif atau melebihi saldo. Karena method ditandai `throws Exception`, pemanggilnya (`main`) harus memakai `try/catch` dan mencetak `e.getMessage()`.

## Soal 5: Praktik Ngoding

Program membaca dua bilangan lalu mencetak `a / b`. `InputMismatchException` menangani input bukan angka, `ArithmeticException` menangani pembagian dengan nol, dan loop diulang sampai berhasil. Blok `finally` mencetak "Proses selesai." di setiap percobaan.

## Cara Menjalankan

Buka terminal di folder `praktikum pertemuan 11`:

```bash
javac *.java
java Soal1
java Soal3
java Soal4
java Soal5
```
