package logicalstatements.loops;

import java.util.Scanner;

public class MaxFactor {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n:");
		int n = sc.nextInt();
		int max = 0;

		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				System.out.println(i);
				max = i;
			}
		}
		System.out.println("Max Factor:" + max);
	}

}
