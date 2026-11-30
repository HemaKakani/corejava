package arrays;

public class MissingNo {

	public static void main(String[] args) {
		int[] arr = { 1, 3, 4, 5, 7, 9 };

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i + 1] - arr[i] != 1) {
				System.out.print((arr[i] + 1) + " ");

			}
		}
	}
}
