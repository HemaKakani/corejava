package arrays;

import java.util.Scanner;

public class KthLargestNo {

	static int[] arr = { 4, 5, 7, 1, 3 };

	static void largest(int k) {

		int large = 0;

		for (int i = 0; i < arr.length; i++) {
			int count = 0;

			for (int j = 0; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					count++;
				}
			}

			if (count == k - 1) {
				large = arr[i];
				break;
			}
		}
		System.out.println("Kth Largest Element is : " + large);

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the K value where you want to check the largest element:");

		int k = sc.nextInt();

		largest(k);

	}

}
