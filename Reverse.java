package operators;

import java.util.Scanner;

//Reverse a Number

public class Reverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter value:");
		int a = sc.nextInt();

		int rev = 0;

		while (a != 0) {
			int digit = a % 10;
			rev = (rev * 10) + digit;
			a = a / 10;
		}
		System.out.println("Reversed value:" + rev);

		sc.close();
	}

}
