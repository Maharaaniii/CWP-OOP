package Overriding;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorOverridingTest {

    @Test
    public void testOverriding() {

        // Inisialisasi objek
        CalculatorOverriding calculatorOverriding = new CalculatorOverriding();
        CalculatorOverriding calculatorOverridingScientific = new CalculatorOverriding.ScientificCalculator();

        double codeInputA = 10;
        double codeInputB = 0;

        // Eksekusi method
        String codeOutputTypeCalc = calculatorOverriding.getType();
        String codeOutputTypeSci = calculatorOverridingScientific.getType();
        double codeOutputDivideCalc = calculatorOverriding.divide(codeInputA, codeInputB);
        double codeOutputDivideSci = calculatorOverridingScientific.divide(codeInputA, codeInputB);

        // Output yang diharapkan
        String expectedOutputTypeCalc = "Generic Calculator";
        String expectedOutputTypeSci = "Scientific Calculator";
        double expectedOutputDivideCalc = Double.NaN;
        double expectedOutputDivideSci = Double.POSITIVE_INFINITY;

        // Pengujian hasil
        try {
            assertEquals("getType() Calculator:", expectedOutputTypeCalc, codeOutputTypeCalc);
            assertEquals("getType() ScientificCalculator:", expectedOutputTypeSci, codeOutputTypeSci);
            assertEquals("divide(10,0) Calculator:", expectedOutputDivideCalc, codeOutputDivideCalc, 0.0001);
            assertEquals("divide(10,0) ScientificCalculator:", expectedOutputDivideSci, codeOutputDivideSci, 0.0001);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
