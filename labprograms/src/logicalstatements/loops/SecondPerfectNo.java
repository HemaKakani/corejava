package logicalstatements.loops;

// find Second perfect number.

public class SecondPerfectNo {

	static boolean isSecondPerfect(int n) {
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		return sum == n;
	}

	public static void main(String[] args) {
		int count = 0;
		for (int i = 1; i <= 100; i++) {
			if (isSecondPerfect(i)) {
				count++;
				if (count == 2) {
					System.out.println(i);
					break;
				}
			}
		}
	}
}
