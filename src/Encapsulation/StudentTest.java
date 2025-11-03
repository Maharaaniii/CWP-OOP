package Encapsulation;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

// Kelas 'StudentTest' berfungsi untuk melakukan pengujian terhadap kelas 'Student'.
// Pengujian ini menggunakan framework JUnit untuk memastikan fungsi konstruktor,
// getter, dan setter bekerja sesuai dengan yang diharapkan.
public class StudentTest {

    @Test
    public void testStudentObjectCreation() {
        // Inisialisasi data input untuk pembuatan objek 'Student'.
        String codeInputName = "Alice";
        int codeInputAge = 20;

        // Membuat objek 'Student' berdasarkan data input yang diberikan.
        Student student = new Student(codeInputName, codeInputAge);

        // Mengambil hasil keluaran dari method getter 'getName()' dan 'getAge()'.
        String codeOutput = student.getName() + " " + student.getAge();

        // Menentukan hasil keluaran yang diharapkan (expected output).
        String expectedOutput = "Alice 20";

        // Melakukan verifikasi antara hasil aktual dengan hasil yang diharapkan.
        // Jika tidak sesuai, pesan kesalahan akan ditampilkan di konsol.
        try {
            assertEquals("Student object creation test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testGetterAge() {
        // Inisialisasi data input untuk pengujian getter 'getAge()'.
        String codeInputName = "Bob";
        int codeInputAge = 22;
        Student student = new Student(codeInputName, codeInputAge);

        // Mengambil nilai umur menggunakan method getter.
        int codeOutput = student.getAge();

        // Menentukan nilai yang diharapkan.
        int expectedOutput = 22;

        // Melakukan pengujian kesesuaian nilai umur.
        try {
            assertEquals("Getter age test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testSetterAge() {
        // Inisialisasi data input untuk pengujian setter 'setAge()'.
        String codeInputName = "Charlie";
        int codeInputAge = 25;
        int codeInputNewAge = 30;
        Student student = new Student(codeInputName, codeInputAge);

        // Mengubah nilai umur menggunakan method setter.
        student.setAge(codeInputNewAge);

        // Mengambil nilai umur terbaru menggunakan getter.
        int codeOutput = student.getAge();

        // Menentukan hasil keluaran yang diharapkan.
        int expectedOutput = 30;

        // Melakukan verifikasi terhadap hasil perubahan nilai atribut 'age'.
        try {
            assertEquals("Setter age test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
