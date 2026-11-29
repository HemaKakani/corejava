package arrays;

public class ContainerMaxWater {

	public static void main(String[] args) {

		int[] a = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

		int max = 0;
		int right = a.length - 1;
		int left = 0;

		while (left < right) {
			int height;
			
			if (a[left] < a[right]) {
				height = a[left];
			} else {
				height = a[right];
			}

			int width = right - left;

			int area = width * height;

			if (area > max) {
				max = area;
			}

			if (a[left] < a[right]) {
				left++;
			} else {
				right--;
			}
		}

		System.out.println("Maximum Water:" + max);
	}
}
