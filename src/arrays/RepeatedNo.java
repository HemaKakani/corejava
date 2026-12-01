package arrays;

public class RepeatedNo {

	public static void main(String[] args) {
		int[] a = { 1, 1, 1, 0, 0, 1, 0 };

		boolean[] b = new boolean[a.length];

		int num = 0;
		for (int i = 0; i < a.length; i++) {
			if (b[i])
				continue;

			int count = 1;

//			boolean x = false;
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					b[j] = true;
					count++;

				}
			}
			if (count > a.length / 2) {
				num = a[i];
				System.out.println(num);
				break;       
			}
		}

//		if (num != 0) {
//			System.out.println(num);
//		} else {
//			System.out.println("No Element Found");
//		}

	}

}
