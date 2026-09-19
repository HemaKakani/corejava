package logicalstatements.loops;

import java.util.Scanner;

//Sum of the digits squares repeatedly until it reaches a single digit 1,If 1 is the last single digit its a happy number.

public class HappyNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number:");
		int n = sc.nextInt();

		n = findHappyNo(n);
		if (n == 1) {
			System.out.println("It is a Happy Number");
		} else {
			System.out.println("It is not a Happy Number");
		}

	}

	static int findHappyNo(int n) {
		int r = 0;
		int sq = 0;
		while (n > 9) {
			int sum = 0;
//			while(n>0)
			for (; n > 0; n = n / 10) {
				r = n % 10;
				sq = r * r;
				sum = sum + sq;
			}
			n = sum;
		}
		return n;
	}

}
