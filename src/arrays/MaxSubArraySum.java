package arrays;

public class MaxSubArraySum {

	public static void main(String[] args) {

		int[] a = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

		int maxSum = 0;
		int startIndex = 0;
		int endIndex = 0;

		for (int i = 0; i < a.length - 1; i++) {

			int sum = a[i];

			for (int j = i + 1; j < a.length; j++) {
				sum += a[j];

				if (sum > maxSum) {
					maxSum = sum;
					startIndex = i;
					endIndex = j;
				}

			}

		}

		System.out.println(maxSum);
		for (int i = startIndex; i <=endIndex; i++) {
//			System.out.print(i+"," );
			
			System.out.print(a[i]+",");
		}
	}
}
