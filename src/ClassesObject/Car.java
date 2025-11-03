package ClassesObject;

// Kelas 'Car' merepresentasikan objek mobil dengan atribut dasar seperti merek, model, dan tahun produksi.
public class Car {
    // Deklarasi atribut (fields) untuk menyimpan informasi mobil.
    private String brand;
    private String model;
    private int year;

    // Konstruktor akan dipanggil saat objek 'Car' dibuat.
    // Konstruktor ini berfungsi untuk menginisialisasi nilai atribut sesuai data yang diberikan.
    public Car(String brand, String model, int year) {
        this.brand = brand;   // 'this' digunakan untuk membedakan antara variabel kelas dan parameter.
        this.model = model;
        this.year = year;
    }

    // Method 'getCarInfo' digunakan untuk menampilkan informasi lengkap mengenai mobil.
    public String getCarInfo() {
        // String.format digunakan untuk menyusun output agar lebih rapi dan mudah dibaca.
        return String.format("%s %s (%d)", this.brand, this.model, this.year);
    }
}
