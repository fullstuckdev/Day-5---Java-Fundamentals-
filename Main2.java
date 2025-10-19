public class Main2 {
    public static void main(String[] args) {

        // mengubah dari integer ke tipe double
        int x = 20;
        double y = x; // otomatis jadi 20.0

        // mengubah dari double ke tipe integer
        double a = 9.99102310230;
        int b = (int) a; // hasil: 9

        // final variable (datanya tidak bisa dirubah)
        final double PI = 3.14159;

        // Aritmetika
        int c = 10;
        int d = 5;
//        System.out.println(c + d); // penjumlahan
//        System.out.println(c - d); // pengurangan
//        System.out.println(c * d); // perkalian
//        System.out.println(c / d); // pembagian
//        System.out.println(c % d); // modulus atau sisa bagi

        int angka1 = 10;
        int angka2 = 20;
        int angka3 = 30;

        // dua hal yang sama
        angka1 += angka2;           // shorthand
        angka1 = angka1 + angka2;   // normal

        // dua hal yang sama
        angka3 -= angka1;           // shorthand
        angka3 = angka3 - angka1;   // normal

        // dua hal yang sama
        angka2 /= angka1;           // shorthand
        angka2 = angka2 / angka1;   // normal

        System.out.println(angka1); // 50
        System.out.println(angka2); // 0
        System.out.println(angka3); // -70

        int angka5 = 10;
        int angka6 = 20;
        int angka7 = 10;
        boolean isActive = true;
        boolean nonActive = false;

        String number = "10";
        int intNumber = 10;

//        if(number == intNumber) {
//            System.out.println("(true)");
//        }else {
//            System.out.println("(false)");
//        }
//
        int angka = 10;

        // cara 1 - ternary
        String hasil = (angka > 5) ? "Lebih besar dari 5" : "kurang dari 5";

        // cara 2 short hand
        if(angka > 5) System.out.println("(true)");
        else System.out.println("(false)");

        // cara 3 normal
        if (angka > 5) {
            System.out.println("(true)");
        } else {
            System.out.println("(false)");
        }

        // &&
        // TRUE && TRUE = TRUE
        // TRUE && FALSE = FALSE
        // FALSE && TRUE = FALSE
        // FALSE && FALSE = FALSE

        // ||
        // TRUE || TRUE = TRUE
        // TRUE || FALSE = TRUE
        // FALSE || TRUE = TRUE
        // FALSE && FALSE = FALSE

        if (isActive && nonActive) {
            System.out.println(true);
        }

        if (isActive || nonActive) {
            System.out.println(false);
        }



        // code ini tidak akan di eksekusi jika masuk return

//        System.out.println(angka5 == angka6); // false
//        System.out.println(angka5 != angka6); // true
//        System.out.println(angka5 < angka6);  // true
//        System.out.println(angka5 > angka6);  // false
//        System.out.println(angka5 <= angka7); // true
    }

    // letakkan method helper di dalam class dan buat static
    static boolean shouldExit(boolean isActive) {
        return isActive;
    }
}
