public class MiniCalculatorTestDrive {
	public static void main(String[] args) {
		MiniCalculator calculator = new MiniCalculator();
	}
	
	public static void test(double expected, double actual) {
		if (Math.abs(expected - actual) <= 0.000001d) {
			Sytem.out.println("OK Expected: " + expected + " - actual " + actual); 
		} else {
			System.out.println("<> Expected: " + expected + " - Actual: " + actual);
		}
	}
	
	
}