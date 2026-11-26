package Modul5;
import java.util.Scanner;

public class BeratPlanet {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan berat Anda di Bumi (lbs): ");
        double beratBumi = in.nextDouble();

        System.out.println("\nPilih Planet:");
        System.out.println("1. Merkurius\n2. Venus\n3. Mars\n4. Jupiter\n5. Saturnus\n6. Uranus\n7. Neptunus");
        System.out.print("Pilihan Anda (1-7): ");
        int pilihan = in.nextInt();

        double faktor = 0;
        String planet = "";

        switch (pilihan) {
            case 1: planet = "Merkurius"; faktor = 0.38; break;
            case 2: planet = "Venus"; faktor = 0.91; break;
            case 3: planet = "Mars"; faktor = 0.38; break;
            case 4: planet = "Jupiter"; faktor = 2.36; break;
            case 5: planet = "Saturnus"; faktor = 0.92; break;
            case 6: planet = "Uranus"; faktor = 0.89; break;
            case 7: planet = "Neptunus"; faktor = 1.13; break;
            default: System.out.println("Pilihan tidak valid");
        }

        if (faktor > 0) {
            double beratPlanet = beratBumi * faktor;
            System.out.println("Your weight on " + planet + " is " + beratPlanet + " lbs.");
        }

        in.close();
    }
}