package logicalstatements.loops;

import java.util.Scanner;

public class LengthPrime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number(n):");
		int n = sc.nextInt();

		int y = n;
		int x = n;

		int d = 10;

		while (y != 0) {
			while (n > 0) { 
				int r = n % d;// 234567
				if (checkPrime(r)) {
					System.out.print(r + " ");
				}
				n=n/10;
			}
			d = d * 10; //100
			n = x; //12345
			y = y / 10; // 123

		}
	}

	static boolean checkPrime(int n) {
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

//			count++;
//			
//			d = d * 10;
//			int n1 = n;
//		
//			while (n1 > (d / 10) - 1) {
//				r = n % d;// 234567
//				if (checkPrime(r)) {
//					System.out.println(r);
//				}
//				n = n / 10;
//			}
//			count++;
//			
//			d = d * 10;
//			int n1 = n;
//			while (n1 > (d / 1000) - 1) {
//				r = n1 % d;// 234567
//				if (checkPrime(r)) {
//					System.out.println(r);
//				}
//				n1 = n1 / 10;
//			}
//			count++;
//			
//			d = d * 100;
//			int n2 = n;
//			while (n2 > (d / 10000) - 1) {
//				r = n2 % d;// 234567
//				if (checkPrime(r)) {
//					System.out.println(r);
//				}
//				n2 = n2 / 10;
//			}
//			d = d * 1000;
//			int n3 = n;
//			while (n3 > (d / 10000) - 1) {
//				r = n3 % d;// 234567
//				if (checkPrime(r)) {
//					System.out.println(r);
//				}
//				n3 = n3 / 10;
//			}
//			d = d * 10000;
//			int n4 = n;
//			while (n4 > (d / 100000) - 1) {
//				r = n4 % d;// 234567
//				if (checkPrime(r)) {
//					System.out.println(r);
//				}
//				n4 = n4 / 10;
//			}
//			d = d * 100000;
//			int n5 = n;
//			while (n5 > (d / 1000000) - 1) {
//				r = n5 % d;// 234567
//				if (checkPrime(r)) {
//					System.out.println(r);
//				}
//				n5 = n5 / 10;
//			}
//		}
