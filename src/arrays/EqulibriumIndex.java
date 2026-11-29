package arrays;

public class EqulibriumIndex {

	public static void main(String[] args) {
		int[] a = { 1, 3, 5, 2, 2 };

		for (int i = 0; i < a.length - 1; i++) {

			int left = i - 1;
			int right = i + 1;

			int leftsum = 0;
			int rightsum = 0;

			while (left >= 0) {
				leftsum += a[left];
				left--;

			}

			while (right < a.length) {
				rightsum += a[right];
				right++;

			}

			if (leftsum == rightsum) {
				System.out.println("Index:" + i + " " + "Element:" + a[i]);
			}
		}

	}

}
