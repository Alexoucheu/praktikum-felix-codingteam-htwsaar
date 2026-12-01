public class MiniCalculatorTestDrive {
	public static void main(String[] args) {
		MiniCalculator calculator = new MiniCalculator();
		
		
		// Aufgabe 1.4.1
		System.out.println("Test: add two positive numbers (3 + 5):");
		test(8, calculator.add(3, 5));
		
		System.out.println("Test: add two negative numbers (-3 + -5):");
		test(-8, calculator.add(-3, -5));
		
		System.out.println("Test: subtract two positive numbers (5 - 2):");
		test(3, calculator.subtract(5, 2));
		
		System.out.println("Test: subtract two negative numbers (-5 - -2):");
		test(-3, calculator.subtract(-5, -2));
		
	}
	
	public static void test(double expected, double actual) {
		if (Math.abs(expected - actual) <= 0.000001d) {
			System.out.println("OK Expected: " + expected + " - actual " + actual + "\n"); 
		} else {
			System.out.println("<> Expected: " + expected + " - Actual: " + actual + "\n");
		}
	}
	
	
}