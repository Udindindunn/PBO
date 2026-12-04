import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total belanja (Rp) : ");
        double belanja = sc.nextDouble();

        double persen;

        if (belanja >= 500000) {
            persen = 0.20;
        } else if (belanja >= 250000) {
            persen = 0.10;
        } else {
            persen = 0.0;
        }

        double potongan = belanja * persen;
        double bayar = belanja - potongan;

        System.out.println("Potongan harga     : Rp " + potongan);
        System.out.println("Total yang dibayar : Rp " + bayar);

        sc.close();
    }
}