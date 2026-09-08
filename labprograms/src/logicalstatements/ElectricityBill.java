package logicalstatements;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Connection Type: (domestic/commercial)");
		String type = sc.next();
		double units = 0;
		int charge = 0;
		double total = 0;
		
		switch (type) {
		case "domestic" -> {
			System.out.println("Domestic type of connection");

			System.out.println("Enter the number of units consumed:");
			units = sc.nextDouble();

			if (units <= 100) {
				charge = 2;
				total = charge * units;
				System.out.println("You are charged 2Rs per unit");
			} else if (units > 300) {
				charge = 3;
				total = charge * units;
				System.out.println("You are charged 3Rs per unit");
			} else {
				System.out.println("Invalid");
			}
			
		}
		case "commercial" -> {
			System.out.println("Commercial type of connection");

			System.out.println("Enter the number of units consumed:");
			units = sc.nextDouble();

			if (units <= 100) {
				charge = 4;
				total = charge * units;
				System.out.println("You are charged 4Rs per unit");
			} else if (units > 100 && units <= 300) {
				charge = 6;
				total = charge * units;
				System.out.println("You are charged 6Rs per unit");
			} else if (units > 300) {
				charge = 8;
				total = charge * units;
				System.out.println("You are charged 8Rs per unit");
			} else {
				System.out.println("Invalid");
			}
			
		}

		}
		System.out.println("Connection Type:" + type);
		System.out.println("Units Consumed:" + units);
		System.out.println("Rate per Unit:" + charge);
		System.out.println("Total Electricity Bill:" + total);
	}
}
