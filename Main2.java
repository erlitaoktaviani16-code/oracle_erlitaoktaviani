package Modul7;

import java.util.Scanner;

public class Main2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int suit1 = (int) (Math.random() * 4.0 + 1);
        int face1 = (int) (Math.random() * 13.0 + 1);
        Card card1 = new Card(suit1, face1);

        int suit2 = (int) (Math.random() * 4.0 + 1);
        int face2 = (int) (Math.random() * 13.0 + 1);
        Card card2 = new Card(suit2, face2);

        int totalPoin = card1.points + card2.points;
        int jumlahKartu = 2;

        System.out.println(card1);
        System.out.println(card2);
        System.out.println("Total poin: " + totalPoin);

        while (totalPoin <= 21 && jumlahKartu < 5) {
            System.out.print("Mau tambah kartu lagi? (y/n): ");
            String jawab = sc.next();

            if (jawab.equalsIgnoreCase("y")) {
                int suitBaru = (int) (Math.random() * 4.0 + 1);
                int faceBaru = (int) (Math.random() * 13.0 + 1);
                Card cardBaru = new Card(suitBaru, faceBaru);

                totalPoin = totalPoin + cardBaru.points;
                jumlahKartu++;

                System.out.println(cardBaru);
                System.out.println("Total poin (" + jumlahKartu + " kartu): " + totalPoin);
            } else {
                break;
            }
        }

        if (totalPoin > 21) {
            System.out.println("Poin melebihi 21!");
        } else if (jumlahKartu == 5) {
            System.out.println("Sudah maksimal 5 kartu.");
        }

        sc.close();
    }
}