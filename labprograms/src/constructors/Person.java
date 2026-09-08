package constructors;

public class Person {

	String name;

	Person(String name) {
		this.name = name;
	}
}

class Student extends Person {

	int rollno;
	String course;

	Student(String name, int rollno, String course) {
		super(name);
		this.rollno = rollno;
		this.course = course;
	}
}

class CollegeStudent extends Student {

	String collegename;

	CollegeStudent(String name, String collegename, int rollno, String course) {
		super(name, rollno, course);
		this.collegename = collegename;
	}

	public static void main(String[] args) {
		CollegeStudent c = new CollegeStudent("Hema", "MLRIT", 22, "ECE");
		c.display();
	}

	void display() {
		System.out.println("Name: " + name);
		System.out.println("Course : " + course);
		System.out.println("College Name: " + collegename);
		System.out.println("Roll No.: " + rollno);
		System.out.println("----------------------------------");
	}
}
