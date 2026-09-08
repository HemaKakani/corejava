package constructors;

public class Count {

	static int count = 0;
	int id;
	String name;

	Count() {
		count++;
	}

	Count(int id, String name) {
		this.id = id;
		this.name = name;
		count++;
	}

	public static void main(String[] args) {
		Count c = new Count();
		Count c1 = new Count(101, "xyz");
		
		System.out.println("Count of Objects: " + count);
		System.out.println("Name: " + c1.name);
		System.out.println("ID: " + c1.id);

	}

}
