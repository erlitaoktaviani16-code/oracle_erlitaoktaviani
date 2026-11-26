package Modul5;
import java.util.Scanner;

public class BeliCat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan tinggi ruangan (ft): ");
        double tinggi = in.nextDouble();
        System.out.print("Masukkan panjang ruangan (ft): ");
        double panjang = in.nextDouble();
        System.out.print("Masukkan lebar ruangan (ft): ");
        double lebar = in.nextDouble();

        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);
        double luasAtap = panjang * lebar;
        double totalLuas = luasDinding + luasAtap;

        int ember5L = (int) (totalLuas / 1500);
        double sisaLuas = totalLuas % 1500;
        int ember1L = (int) Math.ceil(sisaLuas / 300.0);

        int totalBiaya = (ember5L * 15) + (ember1L * 4);

        System.out.println("\n--- Hasil Perhitungan Cat ---");
        System.out.println("Total Luas Yang Dicat: " + totalLuas + " kaki persegi");
        System.out.println("Jumlah Ember 5 Liter ($15): " + ember5L);
        System.out.println("Jumlah Ember 1 Liter ($4): " + ember1L);
        System.out.println("Total Biaya Cat: $" + totalBiaya);

        in.close();
    }
}