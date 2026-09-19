package logicalstatements.loops;

import java.util.Scanner;

public class SumEvenDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value (n):");
		int n = sc.nextInt();

		int sumEven = checkSum(n);
		System.out.println("Sum of Even Digits:" + sumEven);
	}

	static int checkSum(int rev) {
		int sum = 0;
		int r = 0;
		int count = 0;// 12345
		while (rev > 0) {
			r = rev % 10;//54321
			rev = rev / 10;
			if(count % 2 == 0) {
				sum = sum + r;
			}
			count++;
		}
		return sum;
	}

	static int checkRev(int n) {
		int rev = 0;
		int r = 0;
		while (n > 0) {
			rev = rev * 10 + r;
		}
		return rev;
	}
}
