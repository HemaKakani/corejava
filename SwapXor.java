package operators;

public class SwapXor {

	public static void main(String[] args) {
		int a = 4000;
		int b = 650;

		System.out.println("Before swapping:");
		System.out.println("a:" + a);
		System.out.println("b:" + b);

		a = a ^ b;
		b = b ^ a;
		a = a ^ b;

		System.out.println("After swapping:");
		System.out.println("a:" + a);
		System.out.println("b:" + b);
	}

}
