package constructors;

public class Human {

	String name;
	int age;

	Human() {
		System.out.println("human constructor called");
	}

	Human(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public static void main(String[] args) {
		System.out.println("main method started from human");
	}

}

class Personn extends Human {
	{
		System.out.println("instance block called");
	}

	Personn() {
		super();
		System.out.println("person constructor called");
	}

	Personn(String name, int age) {
		super(name, age);
		System.out.println("two arg called");
	}

	public static void main(String[] args) {
		System.out.println("main method started from person");
		Personn p = new Personn();
		p.info();
		Personn p1 = new Personn("Vijay", 51);
		p1.info();
	}

	void info() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
}
