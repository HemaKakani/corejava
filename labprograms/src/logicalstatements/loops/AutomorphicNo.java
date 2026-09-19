package logicalstatements.loops;

import java.util.Scanner;

public class AutomorphicNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number:");
		int n = sc.nextInt();

		automorphicNo(n);
	}

	static void automorphicNo(int n) {

		int temp = n;
		int sq = n * n;
		int count = 0;

		while (temp > 0) {
			count++;
			temp = temp / 10;
		}
//		Iteration 1:
//			temp = 25
//			count = 1
//			temp = 25 / 10 = 2
//		Iteration 2:
//			temp = 2
//			count = 2
//			temp = 2 / 10 = 0

		double r = sq % Math.pow(10, count);
// 		Math.pow(10, 2) = 100
//		r = 625 % 100 = 25

		if (r == n) {
			System.out.println("It is an Automorphic No.");
		} else {
			System.out.println("It is not an Automorphic No.");
		}

	}
}
