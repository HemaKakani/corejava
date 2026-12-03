package logicalstatements.loops;

import java.util.Scanner;

public class SumEvenDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value (n):");
		int n = sc.nextInt(); 

		int sumEven = checkSum(n);
		System.out.println("Sum of Even Digits:" + sumEven);

		sc.close();
	}

	static int checkSum(int n) {
		int sum = 0;
		int r = 0;

		while (n > 0) {
			r = n % 10;
			if (r % 2 == 0) {
				sum = sum + r;
			}
			n = n / 10;
		}
		return sum;
	}
}
