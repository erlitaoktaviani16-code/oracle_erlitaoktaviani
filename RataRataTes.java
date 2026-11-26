package Modul6;
import java.util.Scanner;

public class RataRataTes {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double[] nilaiTes = new double[5];
        double total = 0;

        System.out.println("Masukkan 5 nilai tes mahasiswa (0 - 100):");
        for (int i = 0; i < 5; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            nilaiTes[i] = in.nextDouble();
            total += nilaiTes[i];
        }

        double rataRata = total / 5;
        System.out.println("\nTotal Nilai: " + total);
        System.out.println("Rata-rata nilai mahasiswa adalah: " + rataRata);

        in.close();
    }
}