public class miniproject {
    public static void main(String[] args) {
        // System penilaian

        // final nilainya ini adalah konstan (tidak bisa diubah)
        final double minimum_grade = 60.0; // minimal kelulusan
//        double nilaiAsli = 90;
        double[] nilaiMahasiswa = {78.5, 92.0, 72.1};

        // nilaiMahasiswa[0]; // 78.5
        // nilaiMahasiswa[1]; // 92.0
        // nilaiMahasiswa[2]; // 72.1

        for (int i = 0; i < nilaiMahasiswa.length; i++) {
            // parameter pertama adalah nilai awal.
            // dimana i = 0

            // paramter kedua adalah kondisi. true atau false
            // dimana kondisi di hitung berdasarkan length
            // nilaiMahasiswa.length = 3

            // parameter ketiga adalah increment
            // i++ sama aja dengan i = i + 1 (increment) tambah 1
            // i-- sama aja dengan i = i - 1 (decrement) kurang 1

            // flow
            // 1. dia bakal check variabel awal i = 0
            // 2. check kondisi, kalau misal true. lanjut
            // 3. kalau false, looping berhenti.
            // 4. setiap looping berjalan, i nambah.

            double nilai = nilaiMahasiswa[i];
            int nilaiBulat = (int) nilai;
            boolean isLulus = nilai >= minimum_grade;
            boolean isIstimewa = nilai >= 90;

            System.out.println("\n Mahasiswa # " + (i + 1));
            System.out.println("Nilai Mahasiswa: " + nilai);
            System.out.println("Nilai Bulat: " + nilaiBulat);
            System.out.println("Status: " + (isLulus ? "Lulus" : "Tidak Lulus"));
            System.out.println("Kategori: " + (isIstimewa ? "Istimewa" : "Standar"));
        }

        // casting, proses konversi ke tipe data yang lain
        // untuk case ini, dari double ke integer
//        int nilaiBulat = (int) nilaiAsli; // 78
//
//        // boolean, untuk menentukan apakah lulus atau tidak.
//        boolean isLulus = nilaiAsli >= minimum_grade;
//        boolean isIstimewa = nilaiAsli >= 90;
//
//        // if - else - short hand
//        if (isLulus) System.out.println("Status: Lulus");
//        else System.out.println("Status: Tidak lulus");
//
//        // ternary operator
//        String kategori = isIstimewa ? "Nilai Istimewa" : "Nilai Standar";
//        System.out.println("Kategori: " + kategori);
//
//        if (isLulus && isIstimewa) {
//            System.out.println("Selamat! Kamu lulus dengan nilai tinggi!");
//        } else if (isLulus) {
//            System.out.println("Kamu lulus");
//        } else {
//            System.out.println("Kamu belum lulus. Silahkan coba lagi semester depan");
//        }
    }
}
