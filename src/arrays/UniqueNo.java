package arrays;

public class UniqueNo {

	public static void main(String[] args) {
		int[] a = { 6, 7, 2, 6, 3, 7, 1, 6, 7, 7, 6, 8, 8, 8, 6 };
		boolean[] b = new boolean[a.length];

		for (int i = 0; i < a.length; i++) {
			if (b[i])
				continue;
			
			boolean x=false;
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					b[j] = true;
					x=true;
				}
			}
			if(x) {
				System.out.println(a[i]);
			}
		}

	}

}
