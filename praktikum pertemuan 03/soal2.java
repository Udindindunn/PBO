import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input sebuah angka : ");
        int angka = sc.nextInt();

        int sisa = angka % 2;

        if (sisa == 0) {
            System.out.println(angka + " adalah bilangan genap");
        } else {
            System.out.println(angka + " adalah bilangan ganjil");
        }

        sc.close();
    }
}