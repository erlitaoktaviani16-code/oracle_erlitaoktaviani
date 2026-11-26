package Modul7;

public class Instrument {
    private boolean onSale;
    private double price;
    private int numInStock;

    public Instrument(double price, int numInStock, boolean onSale) {
        this.price = price;
        this.numInStock = numInStock;
        this.onSale = onSale;
    }

    public double getPrice() {
        if (onSale) {
            return price * 0.85;
        }
        return price;
    }

    public double applyEmployeeDiscount() {
        return price * 0.75;
    }

    public boolean getOnSale() { return onSale; }
    public void setOnSale(boolean onSale) { this.onSale = onSale; }
    public double getPriceRaw() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getNumInStock() { return numInStock; }
    public void setNumInStock(int numInStock) { this.numInStock = numInStock; }
}