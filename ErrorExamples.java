package Modul6;
public class ErrorExamples {
    public static void main(String[] args) {
        // a. Contoh Syntax Error (Kurang titik koma / error penulisan)
        // int angka = 10  // Error: ';' expected

        // b. Contoh Logic Error (Seharusnya menghitung rata-rata penjumlahan, tapi salah rumus)
        int a = 10;
        int b = 20;
        int rataRata = a + b; // Seharusnya (a + b) / 2, ini logic error secara hasil

        // c. Contoh Exception (ArithmeticException / pembagian dengan nol)
        int pembagi = 0;
        int hasil = 50 / pembagi; // Akan memicu exception saat runtime
    }
}
