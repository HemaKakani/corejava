package logicalstatements.loops;

import java.util.Scanner;

//Armstrong no. :A number that is equal to the sum of its own digits, each raised to the power of the total number of digits
//153 is an Armstrong number because it has 3 digits, and 1³ + 5³ + 3³ = 1 + 125 + 27 = 153.

public class ArmstrongNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number(n):");
		int n = sc.nextInt();

		int armstrong = findArmstrong(n);
		if (armstrong == n) {
			System.out.println("armstrong");
		} else {
			System.out.println("not an armstrong");
		}
	}

	static int findArmstrong(int n) {
		int sum = 0;
		int r = 0;
		int n1 = n;

		int count = 0;
		while (n > 0) {
			r = n % 10;
			n = n / 10;
			count++;
		}

		while (n1 > 0) {
			int x = n1 % 10;
			n1 = n1 / 10;
//			int product = 1;
//			for (int i = 1; i <= count; i++) {
//				product = product * x;
//			}
			sum = sum + (int) Math.pow(x, count);// or you can write like this --> sum += math.pow(x, count)
//			sum = sum + product;
		}
		return sum;

	}

}
