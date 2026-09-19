package logicalstatements.loops;

public class AlphabetPrime {

	public static void main(String[] args) {
		findChar();
	}

	static void findChar() {
		char character = 'a';
		for (int i = 1; i <= 26; i++) {
			if (isPrime(i)) {
				System.out.println(i + " : " + character);
			}
			character++;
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
