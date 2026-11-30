package Workshop;

import java.util.Scanner;

public class arithmeticOperations {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number: ");
		double num1 = sc.nextDouble();
		System.out.print("Enter second number: ");
		double num2 = sc.nextDouble();
		double sum = num1 + num2;
		double diff = num1 - num2;
		double mul = num1 * num2;
		double div = num1 / num2;
		System.out.println("Addition: " + sum);
		System.out.println("Subtraction: " + diff);
		System.out.println("Multiplication: " + mul);
		System.out.println("Division: " + div);
		sc.close();
		
	}

}
