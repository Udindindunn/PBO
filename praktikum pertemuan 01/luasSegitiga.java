public class luasSegitiga {
    // Fungsi
    static double hitungLuas(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }

    public static void main(String[] args) {
        double alas = 20;     // nilai alas
        double tinggi = 10;    // nilai tinggi
        double luas = hitungLuas(alas, tinggi);
        System.out.println("Alas = " + alas + ", Tinggi = " + tinggi);
        System.out.println("Luas Segitiga = " + luas);
    }
}