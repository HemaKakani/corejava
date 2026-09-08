package logicalstatements.loops;

import java.util.Scanner;

public class PerfectNo {

	static boolean isPerfectNumber(int n) {
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		return sum == n;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter any value (n) :");
		int n = sc.nextInt();

		if (isPerfectNumber(n)) {
			System.out.println("Is a Perfect Number");
		} else {
			System.out.println("Is a Normal Number");
		}
	}

}
