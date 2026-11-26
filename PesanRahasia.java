package Modul5;
import java.util.Scanner;

public class PesanRahasia {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String pesanRahasia = "";
        int count = 0;

        System.out.println("Masukkan 10 angka satu per satu (uji dengan: 5 3 4 4 6 2 6 7 4 1):");

        while (count < 10) {
            System.out.print("Masukkan angka ke-" + (count + 1) + ": ");
            int angka = in.nextInt();
            String huruf = "";
            boolean valid = true;

            switch (angka) {
                case 1: huruf = "D"; break;
                case 2: huruf = "W"; break;
                case 3: huruf = "E"; break;
                case 4: huruf = "L"; break;
                case 5: huruf = "H"; break;
                case 6: huruf = "O"; break;
                case 7: huruf = "R"; break;
                default:
                    System.out.println("Angka belum terpecahkan. Masukkan angka baru.");
                    valid = false;
            }

            if (valid) {
                pesanRahasia += huruf;
                count++;
            }
        }

        System.out.println("\nPesan yang diuraikan: " + pesanRahasia);
        in.close();
    }
}