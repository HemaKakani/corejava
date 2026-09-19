package logicalstatements.loops;

import java.util.Scanner;

public class PrimeNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter valu(n):");
		int n = sc.nextInt();

		if (isPrime(n)) {
			System.out.println("is prime");
		} else {
			System.out.println("not prime");
		}
	}

	static boolean isPrime(int n) {

		for (int i = 2; i <= n; i++) {
			
			if (n % i == 0) {
				return true;
			}
		}
		return false;
	}

//	static boolean isPrime(int n) {
//		int factCount = 0;
//		for (int i = 1; i <= n; i++) {
//
//			if (n % i == 0) {
//				factCount++;
//			}
//		}
//		if (factCount == 2) {
//			return true;
//		}
//		return false;
//	}
	
}
