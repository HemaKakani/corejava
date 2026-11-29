package operators;

public class EvenOdd {

//Should use bitwise & which performs like - (value + 1)==0 ,if satisfied even or else odd

	public static void main(String[] args) {

		int a = 10;
		boolean r = ((a & 1) == 0);
		System.out.println(r);
	}
}
