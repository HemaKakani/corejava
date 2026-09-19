package logicalstatements.loops;

import java.util.Scanner;

public class NthFibonacciNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value:");
		int n = sc.nextInt();


		int sum = nFibonacci(n);
		System.out.println(sum);
	}

	static int nFibonacci(int n) {
		if(n<=0) return 0;
		if(n==1) return 1;
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		for (int i = 2; i <= n; i++) {
			n3 = n1 + n2;
			n1 = n2;
			n2 = n3;
		}
		return n3;
	}
}
