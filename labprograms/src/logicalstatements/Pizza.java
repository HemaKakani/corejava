package logicalstatements;

import java.util.Scanner;

public class Pizza {

	double total;

	public static void main(String[] args) {
		System.out.println("Welcome to Dominoz");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of the pizz you want:");
		char size = sc.next().charAt(0);
		double price = getPizzaPrice(size);

		System.out.println("Enter quantity:");
		int quantity = sc.nextInt();
		double total = calculatePizzaCost(price, quantity);

		System.out.println("Enter distance:");
		int distance = sc.nextInt();
		double totalcharge = calculateDeliveryCharge(distance);

		double finalBill = calculateFinalBill(total, totalcharge);
		System.out.println(finalBill);

		sc.close();
	}

	static double getPizzaPrice(char size) {
		if (size == 'S' || size == 's') {
			return 200;
		} else if (size == 'M' || size == 'm') {
			return 250;
		} else if (size == 'L' || size == 'l') {
			return 300;
		}
		return 0;
	}

	static double calculatePizzaCost(double price, int quantity) {
		double total = price * quantity;
		return total;
	}

	static double calculateDeliveryCharge(double distance) {
		if (distance <= 10) {
			return 100;
		} else if (distance >= 20) {
			return 400;
		}
		return 0;
	}

	static double calculateFinalBill(double price, double delcharge) {
		return price + delcharge;
	}

}
