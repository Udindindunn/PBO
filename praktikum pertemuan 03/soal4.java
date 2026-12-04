import java.util.Scanner;

public class soal4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input kode hari (0-6) : ");
        int kodeHari = sc.nextInt();

        String hari;

        switch (kodeHari) {
            case 0:
                hari = "Minggu";
                break;
            case 1:
                hari = "Senin";
                break;
            case 2:
                hari = "Selasa";
                break;
            case 3:
                hari = "Rabu";
                break;
            case 4:
                hari = "Kamis";
                break;
            case 5:
                hari = "Jumat";
                break;
            case 6:
                hari = "Sabtu";
                break;
            default:
                hari = "Kode hari tidak valid";
        }

        System.out.println("Hari: " + hari);

        sc.close();
    }
}