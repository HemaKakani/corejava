package operators;

import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter marks:");
		int marks = sc.nextInt();

		String grade = (marks < 0 && marks > 100) ? "INVALID"
				: (marks >= 91 && marks <= 100 ? "S"
						: (marks >= 81 && marks <= 90) ? "A"
								: (marks >= 71 && marks <= 80) ? "B"
										: (marks >= 61 && marks <= 70) ? "C"
												: marks >= 41 && marks <= 60 ? "D"
														: marks >= 35 && marks <= 40 ? "E"
																: (marks == 0 && marks < 35) ? "Failed" : "INVALID");
		System.out.println("Grade:" + grade);

		sc.close();
	}
}
