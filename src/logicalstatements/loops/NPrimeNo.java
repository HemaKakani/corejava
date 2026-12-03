package logicalstatements.loops;

import java.util.Scanner;

public class NPrimeNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value (n):");
		int n = sc.nextInt();
		
		checkNPrimeNumbers(n);
	}

	static void checkNPrimeNumbers(int n) {
		int count = 1;
		int n1 = 2;
		for (; count <= n; n1++) {
			if (isPrimeNumber(n1)) {
				System.out.print(n1 + " ");
				count++;
			}
		}
		
//		int count = 0;
//		for (int i = 1; i <= 100; i++) {
//			if (isPrimeNumber(i)) {
//				System.out.println(i);
//				count++;
//
//				if (count <= n){
//					break;
//				}
//			}
//		}
//	}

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
