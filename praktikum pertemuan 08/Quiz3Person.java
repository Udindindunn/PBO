class Person {
   String nama;
   int umur;

   Person(String nama, int umur) {
      this.nama = nama;
      this.umur = umur;
   }

   void info() {
      System.out.println("Nama  : " + nama);
      System.out.println("Umur  : " + umur);
   }
}

class Student extends Person {
   String jurusan;

   Student(String nama, int umur, String jurusan) {
      super(nama, umur);
      this.jurusan = jurusan;
   }

   @Override
   void info() {
      super.info();
      System.out.println("Jurusan : " + jurusan);
   }
}

class Teacher extends Person {
   String mataKuliah;

   Teacher(String nama, int umur, String mataKuliah) {
      super(nama, umur);
      this.mataKuliah = mataKuliah;
   }

   @Override
   void info() {
      super.info();
      System.out.println("Mata Kuliah : " + mataKuliah);
   }
}

public class Quiz3Person {
   public static void main(String[] args) {
      Student s = new Student("Rina", 20, "Informatika");
      Teacher t = new Teacher("Pak Dedi", 40, "Java");

      s.info();
      System.out.println();
      t.info();
   }
}