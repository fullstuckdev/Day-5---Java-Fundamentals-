import java.time.format.DateTimeFormatter;

public class Main {
    void taufik() {
        System.out.println("Halo taufik!");
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.taufik();

        Kosan anak1 = new Kosan();
        Kosan anak2 = new Kosan();
        Mahasiswa m1 = new Mahasiswa("Taufik");
        Mahasiswa m2 = new Mahasiswa("Lintang");
        Mahasiswa m3 = new Mahasiswa("Arsyad");

        m1.setJurusan("Sistem Informasi");

        m1.info();
        m2.info();
        m3.info();


        int age = 25; // integer
        float pi = 3.14f; // float
        char grade = 'A'; // char (1 karakter tunggal)
        boolean isPassed = true; // boolean, true atau false

        String nama = "Taufik"; // local variable

        anak1.jumlahPiring = 8; // static variable (bersama)
        anak1.sendok = 10; // individual

        System.out.println(anak2.jumlahPiring); // ??
        System.out.println(anak2.sendok); // ??

    }
}

class Kosan {
    static int jumlahPiring = 10; // static variable
    int sendok = 1; // instance variable
}

class Mahasiswa {
    static String jurusan = "Teknik Informatika";
    String nama;

    Mahasiswa(String nama) {
        this.nama = nama;
    }

    void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    void info() {
        System.out.println(nama + " jurusan " + jurusan);
    }
}

class Config {
    // ini pakai static karena datanya jarang berubah
    // final berarti datanya tidak bisa diubah di method lain.
    public static final String BASE_URL = "https://dibimbing.com";

}

//class DateUtils {
//    // static adalah value yang jarang berubah
//    public static String formatDate(LocalDate date) {
//        return date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//    }
//}