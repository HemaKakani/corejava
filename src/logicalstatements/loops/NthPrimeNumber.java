package logicalstatements.loops;

import java.util.Scanner;

public class NthPrimeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value (n):");
		int n = sc.nextInt();
		
		checkNthPrime(n);
	}

	static void checkNthPrime(int n) {
		
		int count = 1;
		int n1 = 2;
		int nth = 0;
		for (; count <= n; n1++) {
			if (isPrimeNumber(n1)) {
				nth = n1;
				count++;
			}
		}
		System.out.print("The nth prime number for " + n + " is :" + nth);
	}

	static boolean isPrimeNumber(int n) {
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

}
