package logicalstatements.loops;

//Write a java Program to Print 1 to 100 numbers without using any Loops

public class Numbers {
	
	static int numRec(int n) {
		if (n == 100) {
			System.out.println(n);
			return n;
		}
		System.out.println(n);
		return numRec(n+1);
	}

	public static void main(String[] args) {
		numRec(1);
	}
}
