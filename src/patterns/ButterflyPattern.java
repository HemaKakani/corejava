package patterns;

public class ButterflyPattern {

	public static void main(String[] args) {

		int n = 6;

		for (int i = 1; i < n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			for (int j = 5; j > i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		for (int i = 2; i < n; i++) {
			for (int k = 5; k > i; k--) {
				System.out.print("*");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(" ");
			}
			for (int k = 5; k > i; k--) {
				System.out.print("*");
			}
			System.out.println();
		}

//		for (int i = 1; i < 6; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		
//		for (int i = 1; i < 6; i++) {
//			for (int j = 5; j > i; j--) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		
//		for (int i = 1; i < 6; i++) {
//			for (int j = 5; j > i; j--) {
//				System.out.print(" ");
//			}
//			for (int k = 1; k <= i; k++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		
//		for (int i = 1; i < 6; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print(" ");
//			}
//			for (int k = 5; k > i; k--) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
	}

}
