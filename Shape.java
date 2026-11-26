package Modul7;

public class Shape {
    private int numSides;
    private boolean regular;

    public Shape() {
        numSides = 3;
        regular = true;
    }

    public Shape(int sides, boolean reg) {
        numSides = sides;
        regular = reg;
    }

    public int getNumSides() {
        return numSides;
    }

    public void setNumSides(int sides) {
        numSides = sides;
    }

    public boolean getRegular() {
        return regular;
    }

    public void setRegular(boolean reg) {
        regular = reg;
    }

    public static void main(String[] args) {
        Shape s = new Shape(4, true);
        System.out.println("Sisi: " + s.getNumSides() + ", Beraturan: " + s.getRegular());
    }
}