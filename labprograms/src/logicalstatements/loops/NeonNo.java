package logicalstatements.loops;

import java.util.Scanner;

//Write a Java program to check whether the given number is a Neon Number or not.
//A number is called a Neon Number if the sum of the digits of its square is equal to the original number.
//For example, "9^2 = 81 and 8 + 1 = 9, so 9" is a Neon Number.

public class NeonNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number:");
		int n = sc.nextInt();

		if (findNeonNo(n) == n) {
			System.out.println("It is a Neon No.");
		} else {
			System.out.println("It is not a Neon No.");
		}

	}

	static int findNeonNo(int n) {
		int r = 0;
		int sum = 0;
		int n1 = 0;
		n1 = n * n;
		while (n1 > 0) {
			r = n1 % 10;
			n1 = n1 / 10;
			sum = sum + r;
		}
		return sum;
	}

}
