package logicalstatements.loops;

import java.util.Scanner;

public class StrongNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number (n) :");
		int n = sc.nextInt();
		
		int strong=checkStrong(n);
		if (strong == n) {
			System.out.println("GIven value is a Strong Number");
		}else {
			System.out.println("GIven value is not a Strong Number");
		}
	}

	static int checkStrong(int n) {
		int temp = n;
		int sum = 0;
		for (int i = 0; i < temp; temp = temp / 10) {
			int r = temp % 10;
			sum = sum + (checkFact(r));
		}
		return sum;
	}

	static int checkFact(int n) {
		int fact = 1;
		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		return fact;
	}

}
