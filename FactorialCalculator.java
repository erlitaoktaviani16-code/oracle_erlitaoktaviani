package Modul7;

public class FactorialCalculator {
    public int num = 10;

    public int getFactorial() {
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        return factorial;
    }

    @Override
    public String toString() {
        String teks = "Factorial: " + num + "!=";
        for (int i = 1; i <= num; i++) {
            teks += i;
            if (i < num) {
                teks += "*";
            }
        }
        teks += "=" + getFactorial();
        return teks;
    }

    public static void main(String[] args) {
        FactorialCalculator hitung = new FactorialCalculator();
        System.out.println(hitung.toString());
    }
}c