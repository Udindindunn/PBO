import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean berhasil = false;

        while (!berhasil) {
            try {
                System.out.print("Masukkan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan b: ");
                int b = sc.nextInt();
                System.out.println("Hasil " + a + " / " + b + " = " + (a / b));
                berhasil = true;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa dibagi dengan nol!");
            } finally {
                System.out.println("Proses selesai.");
            }
        }
        sc.close();
    }
}
