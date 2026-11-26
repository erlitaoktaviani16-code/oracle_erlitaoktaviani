package Modul5;

import java.util.Arrays;
import java.util.Scanner;

public class CekAnagram {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan string pertama: ");
        String str1 = in.nextLine();
        System.out.print("Masukkan string kedua: ");
        String str2 = in.nextLine();

        // Mengabaikan spasi, tanda baca, dan mengubah ke huruf kecil
        String bersih1 = str1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String bersih2 = str2.replaceAll("[^a-zA-Z]", "").toLowerCase();

        boolean isAnagram = false;

        if (bersih1.length() == bersih2.length()) {
            char[] arr1 = bersih1.toCharArray();
            char[] arr2 = bersih2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            isAnagram = Arrays.equals(arr1, arr2);
        }

        if (isAnagram) {
            System.out.println("Hasil: Kedua string adalah ANAGRAM!");
        } else {
            System.out.println("Hasil: Kedua string BUKAN anagram.");
        }

        in.close();
    }
}