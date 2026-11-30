package arrays;

public class LargestRecHistogram {

	public static void main(String[] args) {
		int[] heights = { 2, 1, 5, 6, 2, 3 };

		int max = 0;

		for (int i = 0; i < heights.length; i++) {

			int left = i - 1;//1
			int right = i + 1;//3

			int mul = 0;
			int count = 1;//6

			while (left >= 0 && heights[left] >= heights[i]) {
				count++;//3
				left--;//1
			}
			
			while (right < heights.length && heights[right] >= heights[i]) {
				count++;//2
				right++;//4
			}
			
			mul = count * heights[i];

			if (mul > max) {
				max = mul;//2 6 10 6 8 3
			}
		}
		
		System.out.println(max);
	}
}
