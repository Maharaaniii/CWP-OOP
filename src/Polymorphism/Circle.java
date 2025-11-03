package Polymorphism;

public class Circle extends Shape {
    // Kelas turunan dari Shape
    private double radius; 
    // Menyimpan jari-jari lingkaran

    public Circle(double radius) {
        this.radius = radius;
    }
    // Konstruktor untuk inisialisasi radius

    @Override
    public double getArea() {
        return Math.PI * this.radius * this.radius;
    }
    // Menghitung luas lingkaran
}
