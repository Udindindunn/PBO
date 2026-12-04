class Employee {
   String nama;
   int gaji;

   Employee(String nama, int gaji) {
      this.nama = nama;
      this.gaji = gaji;
   }

   void info() {
      System.out.println("Nama  : " + nama);
      System.out.println("Gaji  : Rp " + gaji);
   }
}

class Manager extends Employee {
   Manager(String nama, int gaji) {
      super(nama, gaji);
   }

   void info() {
      System.out.println("Jabatan : Manager");
      super.info();
   }
}

class Programmer extends Employee {
   Programmer(String nama, int gaji) {
      super(nama, gaji);
   }

   void info() {
      System.out.println("Jabatan : Programmer");
      super.info();
   }
}

// class turunan tambahan
class Designer extends Employee {
   Designer(String nama, int gaji) {
      super(nama, gaji);
   }

   void info() {
      System.out.println("Jabatan : Designer");
      super.info();
   }
}

public class Quiz1Employee {
   public static void main(String[] args) {
      Manager m = new Manager("Budi", 8000000);
      Programmer p = new Programmer("Sari", 6000000);
      Designer d = new Designer("Andi", 5000000);

      m.info();
      System.out.println();
      p.info();
      System.out.println();
      d.info();
   }
}