package arrays;

// Frequency of numbers in an array.
public class Frequency {

	public static void main(String[] args) {
		int[] a = { 6, 2, 9, 3, 1, 6, 9, 4, 1 };

		boolean[] b = new boolean[a.length];

		for (int i = 0; i < a.length; i++) {
			if (b[i])
				continue;

			int count = 1;

			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					b[j] = true;
					count++;
				}
			}
			System.out.println(a[i] + " " + count);

		}

	}

}
