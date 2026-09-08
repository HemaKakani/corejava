package constructors;

public class Mobile {

	long mobileno;
	String brand;
	String model;
	double price;

	Mobile(long mobileno, String brand, String model, double price) {
		this.mobileno = mobileno;
		this.brand = brand;
		this.model = model;
		this.price = price;

	}

	Mobile(Mobile b, String model, double price) {
		this.mobileno = b.mobileno;
		this.brand = b.brand;
		this.model = "17-pro";
		this.price = price;

	}

	public static void main(String[] args) {
		Mobile b = new Mobile(7651293760l, "IPhone", "15 Plus", 90000.0);
		Mobile b1 = new Mobile(b, "model", 119000.00);

		b.show();
		b1.show();

	}

	void show() {
		System.out.println("Mobile No.: " + mobileno);
		System.out.println("Brand of Mobile: " + brand);
		System.out.println("Model of Mobile: " + model);
		System.out.println("Price of Mobile: " + price);
		System.out.println("************************");
	}
}
