package logicalstatements.loops;

import java.util.Scanner;

public class PalindromeNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = sc.nextInt();

		int reverse = findPalindrome(n);
		if (reverse == n) {
			System.out.println(reverse);
			System.out.println("It is a Palindrome");
		} else {
			System.out.println("It is not a Palindrome");
		}
	}

	static int findPalindrome(int n) {
		int r = 0;
		int sum = 0;
		int rev = 0;
//		String rev="";
		for (; n > 0; n = n / 10) {
			r = n % 10;
			rev = rev * 10 + r;
		}
		return rev;
	}
}
