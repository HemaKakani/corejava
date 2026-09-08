package constructors;

public class Employee {

	String employeename;
	Double salary;
	String companyname;

	Employee(String employeename, double salary, String companyname) {
		this.employeename = employeename;
		this.salary = salary;
		this.companyname = companyname;
	}

	void display() {
		System.out.println("Name: " + employeename);
		System.out.println("Salary: " + salary);
		System.out.println("Company Name: " + companyname);
		System.out.println("*****************************");
	}

	public static void main(String[] args) {
		Employee e = new Employee("hema", 60000, "xyzz");
		Employee e1 = new Employee("sri", 55000, "dell");

		e.display();
		e1.display();
	}

}
