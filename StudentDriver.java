package Modul4;
public class StudentDriver {
    public static void main(String[] args) {
        Student student = new Student();

        System.out.println("Student Name: "
                + student.fName + " " + student.lName);
        System.out.println("Student ID: " + student.stuId);
        System.out.println("Student Status: " + student.stuStatus);
    }
}