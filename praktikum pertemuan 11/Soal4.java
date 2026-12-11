public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak cukup");
        }
        System.out.println("Penarikan berhasil, sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(100000, 50000);
            tarikSaldo(100000, -5000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            tarikSaldo(100000, 200000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
