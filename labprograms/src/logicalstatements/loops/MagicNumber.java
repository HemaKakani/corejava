package logicalstatements.loops;

import java.util.Scanner;

//Sum of the digits repeatedly until it reaches a single digit 1,If 1 is the last single digit its a magic number.
public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value(n):");
		int n = sc.nextInt();
		
        n=checkMagic(n);
        
		if (n == 1) {
			System.out.println("The value is a Magic Number");
		} else {
			System.out.println("The value is not a Magic Number");
		}

	}

	static int checkMagic(int n) {
		while (n > 9) {
			int sum = 0;
			while (n > 0) {
				int r = n % 10;
				n = n / 10;
				sum = sum + r;
			}
			n = sum;
		}
		return n;
	}

}
