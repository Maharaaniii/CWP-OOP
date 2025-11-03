package Encapsulation;

// Kelas publik 'Student' digunakan sebagai blueprint untuk membuat objek siswa.
// Kelas ini menerapkan konsep *encapsulation* dengan menyembunyikan data menggunakan modifier 'private'.
public class Student {
    // Atribut 'name' dan 'age' disembunyikan (private) agar tidak dapat diakses langsung dari luar kelas.
    private String name;
    private int age;

    // Konstruktor digunakan untuk menginisialisasi nilai awal atribut 'name' dan 'age'
    // saat objek 'Student' dibuat.
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Getter untuk mengakses nilai atribut 'name' dari luar kelas.
    public String getName() {
        return this.name;
    }
    
    // Getter untuk mengakses nilai atribut 'age' dari luar kelas.
    public int getAge() {
        return this.age;
    }
    
    // Setter untuk mengubah nilai atribut 'age' dari luar kelas.
    // Dengan adanya setter, perubahan nilai dapat dikontrol agar tetap sesuai aturan.
    public void setAge(int age) {
        this.age = age;
    }
}
