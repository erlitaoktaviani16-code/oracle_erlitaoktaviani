package Modul7;
class Student {
    String name;
    int credits;
    double gpa;
    int qualityPoints;

    public Student(String n, int c, int qp) {
        name = n;
        credits = c;
        qualityPoints = qp;
        gpa = hitungIP();
    }

    public double hitungIP() {
        return (double) qualityPoints / credits;
    }

    public void updateData(int cBaru, int qpBaru) {
        credits = credits + cBaru;
        qualityPoints = qualityPoints + qpBaru;
        gpa = hitungIP();
    }
}

public class StudentTester {
    public static void main(String[] args) {
        Student mhs1 = new Student("Mary Jones", 14, 46);
        Student mhs2 = new Student("John Stiner", 60, 173);
        Student mhs3 = new Student("Ari Samala", 31, 69);

        System.out.println(mhs1.name + " - IP: " + mhs1.gpa);
        System.out.println(mhs2.name + " - IP: " + mhs2.gpa);
        System.out.println(mhs3.name + " - IP: " + mhs3.gpa);

        mhs3.updateData(13, 52);
        System.out.println("\nSetelah update:");
        System.out.println(mhs3.name + " - Kredit: " + mhs3.credits + ", Poin Mutu: " + mhs3.qualityPoints + ", IP: " + mhs3.gpa);
    }
}