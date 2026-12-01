package arrays;

import java.util.Arrays;

public class PositiveNegative {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, -1, -2, -3 };

		System.out.println("Before Sorting:");
		System.out.println(Arrays.toString(a));

		int posCount = 0, negCount = 0;

		for (int num : a) {
			if (num >= 0) {
				posCount++;
			} else {
				negCount++;
			}
		}

		int[] pos = new int[posCount];
		int[] neg = new int[negCount];

		int p = 0, n = 0;

		for (int num : a) {
			if (num >= 0) {
				pos[p++] = num;
			} else {
				neg[n++] = num;
			}
		}

		int i = 0, ni = 0, pi = 0;

		while (i < a.length) {
			
			if (i % 2 == 0 && pi < pos.length) {
				a[i] = pos[pi++];
			} 
			else if (i % 2 != 0 && ni < neg.length) {
				a[i] = neg[ni++];
			} 
			else if (pi < pos.length) {
				a[i] = pos[pi++];
			}
			else if (ni < neg.length) {
				a[i] = neg[ni++];
			}

			i++;
		}

		System.out.println("After Sorting:");
		System.out.println(Arrays.toString(a));
	}

}
