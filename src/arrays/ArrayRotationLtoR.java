package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRotationLtoR {

	public static void main(String[] args) {

		int[] a = { 10, 20, 30, 40, 50 };

		System.out.println("Before Array Rotation:");
		System.out.println(Arrays.toString(a));

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many times you want to roate the array:");
		int r = sc.nextInt();

		reverseArrayLtoR(a, r);
		System.out.println("After Array Rotation:");
		System.out.println(Arrays.toString(a));
	}

	static void reverseArrayLtoR(int[] a, int r) {

		int start = 0;
		int end = a.length - 1;

		reverseArray(a, start, end);
		reverseArray(a, start, r);
		reverseArray(a, r + 1, end);

	}

	static void reverseArray(int[] a, int start, int end) {

		int temp = 0;

		while (start < end) {
			temp = a[end];
			a[end] = a[start];
			a[start] = temp;
			start++;
			end--;
		}

	}

}
