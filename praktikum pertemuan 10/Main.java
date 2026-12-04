
public class Main {
    public static void main(String[] args) {
        Hewan hewan1 = new Burung();
        Hewan hewan2 = new Ikan();
        Hewan hewan3 = new Kucing();

        System.out.println("=== KEMAMPUAN KHUSUS HEWAN ===");
        hewan1.kemampuanKhusus();
        hewan2.kemampuanKhusus();
        hewan3.kemampuanKhusus();
    }
}