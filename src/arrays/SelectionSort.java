package arrays;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] a = { 4, 8, 1, 2, 9,4, 5, 6, 3 };// 1,2,3,4,5,6,8,9

		System.out.println("Before Sorting:");
		System.out.println(Arrays.toString(a));

		for (int i = 0; i < a.length - 1; i++) {
			int minIndex = i;// 5

			for (int j = i + 1; j < a.length; j++) {// 6
				if (a[j] < a[minIndex]) {
					minIndex = j;// 2 3

				}
			}
			int temp = a[i];
			a[i] = a[minIndex];
			a[minIndex] = temp;
		}

		System.out.println("After Sorting:");
		System.out.println(Arrays.toString(a));

	}

}
