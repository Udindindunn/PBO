class Fruits {
   String nama;
   String warna;

   Fruits(String nama, String warna) {
      this.nama = nama;
      this.warna = warna;
   }

   void info() {
      System.out.println("Buah  : " + nama);
      System.out.println("Warna : " + warna);
   }
}

class Apple extends Fruits {
   Apple() {
      super("Apel", "Merah");
   }
}

class Banana extends Fruits {
   Banana() {
      super("Pisang", "Kuning");
   }
}

class Orange extends Fruits {
   Orange() {
      super("Jeruk", "Oranye");
   }
}

public class Quiz2Fruits {
   public static void main(String[] args) {
      Apple a = new Apple();
      Banana b = new Banana();
      Orange o = new Orange();

      a.info();
      System.out.println();
      b.info();
      System.out.println();
      o.info();
   }
}