package arrays;

public class SumNextPrevious {

	public static void main(String[] args) {
		int[] a = { 1, 3, 4, 7, 0, 9 };
		int[] temp = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			
			if (i == 0) {
				temp[i] = a[i + 1];
			} else if (i == a.length-1) {
				temp[i] = a[i - 1];
			} else {
				temp[i] = a[i + 1] + a[i - 1];
			}
			
			System.out.print(temp[i] + " ");
		}

	}
}
