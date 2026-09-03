package operators;

public class Maximum {

	public static void main(String[] args) {
		int a = 100;
		int b = 200;
		int c = 250;
		String	 result = (a>b && a>c)?"a is max":((b>a && b>c)?"b is max":"c is max");
		System.out.println("a:" + a);
		System.out.println("b:" + b);
		System.out.println("c:" + c);
		System.out.println("Result:" + result);
	}

}
