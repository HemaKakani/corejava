package logicalstatements;

import java.util.Scanner;

//Write a Java Program that takes a Integer as input
//→› if the Integer is only Divisible By 3 Print "Fizz"
//-› if the Integer is only Divisible By 5 Print "Buzz"
//- is the Integer is Divisible by Both 3, 5 then print "Fizz Buzz" using conditional statements 

public class Divisible {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Integer n:");
		int n = sc.nextInt();

		if (n % 3 == 0 && n % 5 == 0) {
			System.out.println("Fizz Buzz");
		} else if (n % 3 == 0) {
			System.out.println("Fizz");
		} else if (n % 5 == 0) {
			System.out.println("Buzz");
		} else {
			System.out.println("Not divisible by any of them!");
		}

		sc.close();
	}

}
