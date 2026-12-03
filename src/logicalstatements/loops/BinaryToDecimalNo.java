package logicalstatements.loops;

import java.util.Scanner;

public class BinaryToDecimalNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number:");
		int n = sc.nextInt();
		
		int sum=0;
		int count=0;
		while(n>0) {
			
			int r=n%10;
			n=n/10;
			
			sum += r* (int) (Math.pow(2, count));
			count++;
		}
		System.out.println(sum);
	}

}
