package logicalstatements;

import java.util.Scanner;

public class Arithmetic {

	public static void main(String[] args) {

		String yn = "";

		Scanner sc = new Scanner(System.in);


		do {
			
			System.out.println("Enter value1:");
			int value1 = sc.nextInt();
			
			System.out.println("Enter value2:");
			int value2 = sc.nextInt();

			System.out.println("Enter the operator for your required operation");
			String sym = sc.next();

			double result = 0;

			switch (sym) {

			case "+" -> {
				System.out.println("Addition:");
				result = (value1 + value2);
			}
			
			case "-" -> {
				System.out.println("Subtraction:");
				result = (value1 - value2);
			}

			case "*" -> {
				System.out.println("Multiplication:");
				result = (value1 * value2);
			}

			case "/" -> {
				System.out.println("Division for Quotient:");
				result = (value1 / value2);
			}

			case "%" -> {
				System.out.println("Division for Reminder:");
				result = (value1 % value2);
			}

			default -> System.out.println("Entered operator is invalid");

			}
			
			System.out.println("Resulted value:" + result);
			System.out.println("Do you want to continue? If yes - press Y ,If no - press N");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));
		
		System.out.println("EXIT");

	}

}
