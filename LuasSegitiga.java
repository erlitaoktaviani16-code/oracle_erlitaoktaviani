package Modul4;
import java.util.Scanner;

public class LuasSegitiga {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan alas segitiga: ");
        double a = in.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double t = in.nextDouble();

        double A = 0.5 * a * t;
        System.out.println("Luas Segitiga: " + A);

        in.close();
    }
}