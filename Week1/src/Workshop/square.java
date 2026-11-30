package Workshop;

import java.util.Scanner;

public class square {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length of side: ");
		double length = sc.nextDouble();
		double area = length * length;
		System.out.println("Area of square is " + area);
		sc.close();
	}

}
