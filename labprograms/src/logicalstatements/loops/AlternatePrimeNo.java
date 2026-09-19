package logicalstatements.loops;

public class AlternatePrimeNo {

	public static void main(String[] args) {
		int count = 0;
		for (int i = 1; i <= 100; i++) {
			if (isPrime(i)) {
				if (count % 2 == 0) {
					System.out.println(i);
				}
				count++;
			}
		}
	}

	static boolean isPrime(int n) {
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}
}
