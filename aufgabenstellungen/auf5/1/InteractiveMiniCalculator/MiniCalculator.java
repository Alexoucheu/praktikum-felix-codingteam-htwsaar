import java.util.Scanner;

public class MiniCalculator {
	public static void main(String[] args) {
		MiniCalculator calculator = new MiniCalculator();
		Scanner eingabe = new Scanner(System.in);
		
		System.out.println("Enter your first number: ");
		double num1 = eingabe.nextInt();

		System.out.println("Enter your second number: ");
		double num2 = eingabe.nextInt();
		
		/*
		// Iteration 2
		System.out.println(calculator.add(num1, num2));
		*/
		
		System.out.println("Enter your operator: ");
		String op = eingabe.next();
		
		// Check operator
		if (op.equals("+")) {
			System.out.println(calculator.add(num1, num2));
		} else if (op.equals("-")) {
			System.out.println(calculator.subtract(num1, num2));
		} else if (op.equals("*")) {
			System.out.println(calculator.mult(num1, num2));
		} else if (op.equals("/")) {
			// Check division by 0
			if (num2 == 0) {
				System.out.println("Error: cannot divide by 0.");
			} else {
				System.out.println(calculator.div(num1, num2));
			}
		} else {
			System.out.println("Invalid operator");
		}
		
		eingabe.close();
	}
	
	
	public double add(double num1, double num2) {
		return num1 + num2;
	}
	
	public double subtract(double num1, double num2) {
		return num1 - num2;
	}
	
	public double div(double num1, double num2) {
		return num1 / num2;
	}
	
	public double mult(double num1, double num2) {
		return num1 * num2;
	}
	
	
}