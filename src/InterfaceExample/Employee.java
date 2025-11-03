package InterfaceExample;

// Kelas 'Employee' mengimplementasikan interface 'Payable'.
// Artinya, kelas ini wajib menyediakan implementasi dari seluruh method yang dideklarasikan di interface tersebut.
public class Employee implements Payable {

    // Atribut 'salary' digunakan untuk menyimpan nilai gaji karyawan.
    private double salary;

    // Konstruktor digunakan untuk menginisialisasi nilai gaji saat objek 'Employee' dibuat.
    public Employee(double salary) {
        this.salary = salary;
    }

    // Implementasi konkret dari method 'getPaymentAmount()' yang berasal dari interface 'Payable'.
    // Method ini mengembalikan nilai gaji karyawan dalam bentuk tipe data double.
    @Override
    public double getPaymentAmount() {
        return this.salary;
    }
}
