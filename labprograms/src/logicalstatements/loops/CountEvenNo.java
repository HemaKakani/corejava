package logicalstatements.loops;

import java.util.Scanner;

public class CountEvenNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value(n):");
		int n = sc.nextInt();

		int count = 0;
		int r = 0;

		for (; n > 0; n = n / 10) {
			r = n % 10;
			if (r % 2 == 0) {
				count++;
			}
		}

		System.out.println("Even Number Count:" + count);

	}

}
