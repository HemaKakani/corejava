package operators;

import java.util.Scanner;

//Check power of 2 

public class Power {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a:");
		int a = sc.nextInt();

		int result = (a & (a - 1));
		System.out.println("Power:" + result);

		sc.close();
	}

}
