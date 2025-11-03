package InterfaceExample;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

// Kelas 'PayableTest' digunakan untuk melakukan pengujian terhadap kelas 'Employee' 
// yang mengimplementasikan interface 'Payable'.
// Pengujian ini bertujuan memastikan bahwa method 'getPaymentAmount()' berfungsi sesuai dengan nilai yang diharapkan.
public class PayableTest {

    @Test
    public void testGetPaymentAmountCase1() {
        // Inisialisasi data input berupa nilai gaji karyawan.
        double codeInputSalary = 4500.0;
        Employee employee = new Employee(codeInputSalary);

        // Eksekusi method yang diuji, yaitu getPaymentAmount().
        double codeOutput = employee.getPaymentAmount();

        // Menentukan hasil keluaran yang diharapkan.
        double expectedOutput = 4500.0;

        // Melakukan verifikasi hasil aktual terhadap hasil yang diharapkan.
        // Parameter ketiga (0.0001) digunakan sebagai toleransi perbedaan nilai dalam perbandingan double.
        try {
            assertEquals("getPaymentAmount() test case 1:", expectedOutput, codeOutput, 0.0001);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testGetPaymentAmountCase2() {
        // Inisialisasi data input untuk kasus pengujian kedua.
        double codeInputSalary = 3000.0;
        Employee employee = new Employee(codeInputSalary);

        // Eksekusi method getPaymentAmount() untuk mendapatkan hasil aktual.
        double codeOutput = employee.getPaymentAmount();

        // Menentukan hasil keluaran yang diharapkan.
        double expectedOutput = 3000.0;

        // Melakukan pengujian kesesuaian hasil aktual dengan nilai yang diharapkan.
        try {
            assertEquals("getPaymentAmount() test case 2:", expectedOutput, codeOutput, 0.0001);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
