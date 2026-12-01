package arrays;

public class SecondMax {

	public static void main(String[] args) {
		
		int a[] = { 5, 7, 2, 1, 0, 6 };

		int max = Integer.MIN_VALUE;
		int secMax = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				secMax = max;
				max = a[i];
			} else if (a[i] > secMax) {
				secMax = a[i];
			}

		}
		System.out.println("Max value:" + max);
		System.out.println("Second Max value:" + secMax);

	}

}
