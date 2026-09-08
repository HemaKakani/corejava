package constructors;

public class Flower {
	String name = "Jasmine";
	String color = "White";
}

class Rose extends Flower {
	String name = "Lily";
	String color = "Pink";

	public static void main(String[] args) {
		System.out.println("main method started");
		Rose r = new Rose();
		r.roseinfo();
	}

	void roseinfo() {
		System.out.println("Name of the Flower: " + name);
		System.out.println("Color of the Flower : " + color);
		System.out.println("**************************");
		System.out.println("Name of the Flower: " + super.name);
		System.out.println("Color of the Flower : " + super.color);
	}
}