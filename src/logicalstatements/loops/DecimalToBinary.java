package logicalstatements.loops;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number:");
		int n = sc.nextInt();
		convertDecimalToBinary(n);
	}

	static void convertDecimalToBinary(int n) {
		String s = "";
		int r = 0;
		while (n > 0) {
			r = n % 2;
			n = n / 2;
			s = r + s;
		}
		System.out.println("Binary Number is: " + s);
	}

}
