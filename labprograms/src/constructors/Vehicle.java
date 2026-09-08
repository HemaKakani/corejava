package constructors;

public class Vehicle {

	String type;

	Vehicle(String type) {
		this.type = type;
	}
}

class Car extends Vehicle {
	String brand;
	double price;

	Car(String type, String brand, double price) {
		super(type);
		this.brand = brand;
		this.price = price;
	}
}

class Electriccar extends Car {
	int batterycapacity;

	Electriccar(String type, String brand, double price, int batterycapacity) {
		super(type, brand, price);
		this.batterycapacity = batterycapacity;
		System.out.println("electric vehicle called");
	}

	public static void main(String[] args) {
		Electriccar e = new Electriccar("automatic", "KIA", 500000, 40000);
		e.display();
	}

	void display() {
		System.out.println("Type of Car: " + type);
		System.out.println("Brand of Car: " + brand);
		System.out.println("Price of Car: " + price);
		System.out.println("Batterycapacity of Car: " + batterycapacity);
		System.out.println("*******************************");
	}
}
