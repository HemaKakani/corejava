package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRotationRtoL {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8 };

		System.out.println("Before Array Rotation:");
		System.out.println(Arrays.toString(a));

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many times you want to rotate:");
		int r = sc.nextInt();

		reverseArrayRtoL(a, r);

		System.out.println("After Array Rotation:");
		System.out.println(Arrays.toString(a));

	}

	static void reverseArrayRtoL(int[] a, int r) {

		int start = 0;
		int end = a.length - 1;

		reverseArray(a, start, end);
		reverseArray(a, start, r - 1);
		reverseArray(a, r, end);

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
