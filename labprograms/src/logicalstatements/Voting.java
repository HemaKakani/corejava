package logicalstatements;

import java.util.Scanner;

public class Voting {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your age:");
		int age = sc.nextInt();

		if (age >= 18) {
			System.out.println("Eligible for voting");

			System.out.println("Enter your gender:");
			char gender = sc.next().charAt(0);
			if (gender == 'M' || gender == 'F') {
				System.out.println("This gender is eligible");

				System.out.println("Enter VoterID:");
				int votId = sc.nextInt();
				displayUser();
				System.out.println("Enter which candidate or user you want to vote for: ");
				int user = sc.nextInt();
				switch (user) {
				case 1 -> System.out.println("You have voted for Hema");
				case 2 -> System.out.println("You have voted for Sridevi");
				case 3 -> System.out.println("You have voted for Laasya");
				case 4 -> System.out.println("You have voted for Harini");
				default -> System.out.println("");
				}
				 System.out.println("Thanks for Voting To NOTA");

			} else {
				System.out.println("Not eligible");
			}
		} else {
			System.out.println("Age is not eligible , you should have atleast 18 years");
		}

		sc.close();
	}

	static void displayUser() {
		System.out.println("First candidate : Hema" + "" + "UserId = 1");
		System.out.println("Second candidate : Sridevi" + "" + "UserId = 2");
		System.out.println("Third candidate : Laasya" + "" + "UserId = 3");
		System.out.println("Fourth candidate : Harini" + "" + "UserId = 4");
	}
}
