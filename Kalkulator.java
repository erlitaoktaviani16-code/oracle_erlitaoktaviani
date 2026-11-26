package Modul5;
import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double num1 = in.nextDouble();
        System.out.print("Masukkan operator (+, -, *, /, %): ");
        char op = in.next().charAt(0);
        System.out.print("Masukkan angka kedua: ");
        double num2 = in.nextDouble();

        // Logika Switch
        System.out.print("Hasil (Switch): ");
        switch (op) {
            case '+': System.out.println(num1 + num2); break;
            case '-': System.out.println(num1 - num2); break;
            case '*': System.out.println(num1 * num2); break;
            case '/': System.out.println(num1 / num2); break;
            case '%': System.out.println(num1 % num2); break;
            default: System.out.println("Operator tidak valid");
        }

        // Logika If-Else
        System.out.print("Hasil (If-Else): ");
        if (op == '+') System.out.println(num1 + num2);
        else if (op == '-') System.out.println(num1 - num2);
        else if (op == '*') System.out.println(num1 * num2);
        else if (op == '/') System.out.println(num1 / num2);
        else if (op == '%') System.out.println(num1 % num2);
        else System.out.println("Operator tidak valid");

        in.close();
    }
}