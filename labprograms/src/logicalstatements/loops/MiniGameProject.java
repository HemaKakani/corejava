package logicalstatements.loops;

import java.util.Random;
import java.util.Scanner;

public class MiniGameProject {

	public static void main(String[] args) {
		Random r = new Random();
		int x = r.nextInt(1, 10);

		Scanner sc = new Scanner(System.in);
		int count = 3;
		
		for (int i = 1; i <= 3; i++) {
			System.out.println("Enter any number to guess:");
			int num = sc.nextInt();
			count--;
			
			if (x == num) {
				System.out.println("Congratulations! You Won");
				break;
			} else {
				System.out.println("Wrong Try." + count + "chances left");
			}
			if (count == 0) {
				System.out.println("Better Luck next time.");
			}
		}

	}

}
