package Overriding;

public class CalculatorOverriding {

    // Method akan dioverride oleh subclass
    public String getType() {
        return "Generic Calculator";
    }

    // Pembagian standar, hasil NaN jika b = 0
    public double divide(double a, double b) {
        if (b == 0) {
            return Double.NaN;
        }
        return a / b;
    }

    public static class ScientificCalculator extends CalculatorOverriding {

        // Override getType() dengan versi khusus
        @Override
        public String getType() {
            return "Scientific Calculator";
        }

        // Override divide(), hasil ∞ jika b = 0
        @Override
        public double divide(double a, double b) {
            if (b == 0) {
                return Double.POSITIVE_INFINITY;
            }
            return a / b;
        }
    }
}
