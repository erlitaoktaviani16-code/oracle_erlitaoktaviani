package Modul4;
import java.util.Scanner;

public class GalToLitScanner {
    public static void main(String[] args) {
        // Mendeklarasikan instance dari class Scanner
        Scanner in = new Scanner(System.in);

        // Meminta input jumlah galon dari pengguna
        System.out.print("Masukkan jumlah galon: ");
        double gallons = in.nextDouble();
        
        double liters = 0;
        
        // Proses perhitungan konversi
        liters = gallons * 3.785;
        
        // Menampilkan hasil output ke pengguna
        System.out.println(gallons + " gallons equals " + liters + " liters");
        
        in.close();
    }
}