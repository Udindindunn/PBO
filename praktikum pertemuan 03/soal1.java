import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input angka pertama : ");
        int a = sc.nextInt();

        System.out.print("Input angka kedua   : ");
        int b = sc.nextInt();

        if (a == b) {
            System.out.println("Kedua angka nilainya sama.");
        } else if (a > b) {
            System.out.println("Angka terbesar: " + a);
        } else {
            System.out.println("Angka terbesar: " + b);
        }

        sc.close();
    }
}