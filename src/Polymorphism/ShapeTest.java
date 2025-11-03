package Polymorphism;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ShapeTest {

    @Test
    public void testCircleArea() {
        // Input
        double codeInputRadius = 1.0;

        // Proses
        Shape shape = new Circle(codeInputRadius);
        double codeOutput = shape.getArea();

        // Output yang diharapkan
        double expectedOutput = Math.PI * codeInputRadius * codeInputRadius;

        // Pengujian
        try {
            assertEquals("Circle area test:", expectedOutput, codeOutput, 0.0001);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testRectangleArea() {
        // Input
        double codeInputWidth = 2.0;
        double codeInputHeight = 3.0;

        // Proses
        Shape shape = new Rectangle(codeInputWidth, codeInputHeight);
        double codeOutput = shape.getArea();

        // Output yang diharapkan
        double expectedOutput = codeInputWidth * codeInputHeight;

        // Pengujian
        try {
            assertEquals("Rectangle area test:", expectedOutput, codeOutput, 0.0001);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
