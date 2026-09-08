package logicalstatements;

import java.util.Scanner;

public class Day {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the day:");
		String day = sc.next().toUpperCase();

		switch (day) {

		case "MON" -> System.out.println("Week starts back to routine!");

		case "TUE", "WED", "THURS" -> System.out.println("You are in the mid week");

		case "FRI" -> System.out.println("Almost weekend it begins tonight");

		case "SAT", "SUN" -> System.out.println("It's weekend!Let's enjoy");

		default -> System.out.println("Wrong entry.This day doesn't exist");

		}
	}
}
