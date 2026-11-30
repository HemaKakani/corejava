package arrays;

public class MissingMultipleNo {

	public static void main(String[] args) {
		int[] a = { 1, 4, 5, 9, 11 };

		for (int i = 0; i < a.length - 1; i++) {
			int start = a[i];
			int end = a[i + 1];

			for (int j = start + 1; j < end; j++) {
				System.out.print(j + " ");
			}
		}

	}

}
