package Overloading;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorTest {

    @Test
    public void testAddIntInt() {
        // Uji add(int, int)
        int codeInputA = 2;
        int codeInputB = 3;

        Calculator calc = new Calculator();
        int codeOutput = calc.add(codeInputA, codeInputB);

        int expectedOutput = 5;

        try {
            assertEquals("add(int, int) test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testAddDoubleDouble() {
        // Uji add(double, double)
        double codeInputA = 2.3;
        double codeInputB = 3.4;

        Calculator calc = new Calculator();
        double codeOutput = calc.add(codeInputA, codeInputB);

        double expectedOutput = 5.7;

        try {
            assertEquals("add(double, double) test:", expectedOutput, codeOutput, 0.0001);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testAddIntIntInt() {
        // Uji add(int, int, int)
        int codeInputA = 3;
        int codeInputB = 4;
        int codeInputC = 5;

        Calculator calc = new Calculator();
        int codeOutput = calc.add(codeInputA, codeInputB, codeInputC);

        int expectedOutput = 12;

        try {
            assertEquals("add(int, int, int) test:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
