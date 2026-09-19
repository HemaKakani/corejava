package logicalstatements.loops;

//Write a Java Program to print the Alphabet characters in the even position
//Output: -  2 -› B
//           4-> D
//           6-> F

public class Character {

	static void findChar() {
		char character = 'a';
		for (int i = 1; i <= 26; i++) {
			if (i % 2 == 0) {
				System.out.println(i + " : " + character);
			}
			character++ ;
		}
	}

	public static void main(String[] args) {
		findChar();
	}
}
