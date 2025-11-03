package Polymorphism;

public class Rectangle extends Shape {
    // Kelas turunan dari Shape

    private double width;
    private double height;
    // Menyimpan lebar dan tinggi

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    // Konstruktor untuk inisialisasi

    @Override
    public double getArea() {
        return this.width * this.height;
    }
    // Menghitung luas persegi panjang
}
