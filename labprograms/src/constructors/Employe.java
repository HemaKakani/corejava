package constructors;

public class Employe {

	String employeeName;
	int salary;
	boolean doorpower;
	boolean blocked;

	void checkAccess() {
		System.out.println("EmployeeName:" + employeeName);
		System.out.println("Salary:" + salary);
		System.out.println("Door power:" + doorpower);
		System.out.println("Blocked:" + blocked);
		System.out.println("Access granted:" + (doorpower && !blocked));
		System.out.println("Access granted:" + ((doorpower && !blocked) ? "YES" : "NO"));
		System.out.println("************************");
	}

	Employe(String employeeName, int salary, boolean doorpower, boolean blocked) {
		this.employeeName = employeeName;
		this.salary = salary;
		this.doorpower = doorpower;
		this.blocked = blocked;
	}

	public static void main(String[] args) {
		Employe e = new Employe("ABC", 100000, true, true);
		e.checkAccess();
		Employe e1 = new Employe("xyz", 100000, true, false);
		e1.checkAccess();
	}
}
