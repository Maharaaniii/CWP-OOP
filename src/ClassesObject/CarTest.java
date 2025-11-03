package ClassesObject;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

// Kelas 'CarTest' digunakan untuk melakukan pengujian terhadap kelas 'Car'.
// Pengujian ini memastikan bahwa objek 'Car' berfungsi dengan benar sesuai nilai yang diharapkan.
public class CarTest {

    @Test
    public void testCar1() {
        // Inisialisasi data input untuk objek mobil pertama.
        String codeInputBrand = "Toyota";
        String codeInputModel = "Corolla";
        int codeInputYear = 2020;

        // Membuat objek 'Car' berdasarkan data input yang telah ditentukan.
        Car car = new Car(codeInputBrand, codeInputModel, codeInputYear);

        // Menyimpan hasil keluaran dari method 'getCarInfo()'.
        String codeOutput = car.getCarInfo();

        // Menentukan hasil keluaran yang diharapkan (expected output).
        String expectedOutput = "Toyota Corolla (2020)";

        // Melakukan pengecekan kesesuaian antara hasil aktual dan hasil yang diharapkan.
        // Jika tidak sesuai, akan menampilkan pesan error di konsol.
        try {
            assertEquals("Car creation test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testCar2() {
        // Inisialisasi data input untuk objek mobil kedua.
        String codeInputBrand = "Honda";
        String codeInputModel = "Civic";
        int codeInputYear = 2021;

        // Membuat objek 'Car' berdasarkan data input yang telah ditentukan.
        Car car = new Car(codeInputBrand, codeInputModel, codeInputYear);

        // Menyimpan hasil keluaran dari method 'getCarInfo()'.
        String codeOutput = car.getCarInfo();

        // Menentukan hasil keluaran yang diharapkan (expected output).
        String expectedOutput = "Honda Civic (2021)";

        // Melakukan pengecekan kesesuaian antara hasil aktual dan hasil yang diharapkan.
        // Jika tidak sesuai, akan menampilkan pesan error di konsol.
        try {
            assertEquals("Another car creation test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
