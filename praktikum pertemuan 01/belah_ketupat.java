import java.util.Scanner;

public class belah_ketupat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan d1: ");
        double d1 = input.nextDouble();

        System.out.print("Masukkan d2: ");
        double d2 = input.nextDouble();

        double luas = 0.5 * d1 * d2;

        System.out.println("Luas = " + luas);

        input.close();
    }
}