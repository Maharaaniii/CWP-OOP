package Overloading;

// Kelas 'Calculator' menunjukkan contoh penerapan konsep *method overloading* dalam Java.
public class Calculator {

    // Method add() versi 1: menjumlahkan dua bilangan bertipe integer.
    public int add(int a, int b) {
        return a + b;
    }
    
    // Method add() versi 2: menjumlahkan dua bilangan bertipe double.
    public double add(double a, double b) {
        return a + b;
    }
    
    // Method add() versi 3: menjumlahkan tiga bilangan bertipe integer.
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}
