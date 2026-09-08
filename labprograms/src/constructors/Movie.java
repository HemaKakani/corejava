package constructors;

public class Movie {

	String moviename;
	String hero;
	String heroine;
	double budget;

	Movie(String moviename, String hero, String heroine, double budget) {
		this.moviename = moviename;
		this.hero = hero;
		this.heroine = heroine;
		this.budget = budget;
	}

	Movie(Movie m, String moviename, String hero) {
		this.moviename = moviename;
		this.hero = hero;
		this.heroine = m.heroine;
		this.budget = m.budget;
	}

	public static void main(String[] args) {
		Movie m = new Movie("Varanasi", "Bob", "Priyanka", 3000000.00);
		m.display();
		Movie m1 = new Movie(m, "Pokiri", "Babuuu");
		m1.display();
	}

	void display() {
		System.out.println("Movie Name: " + moviename);
		System.out.println("Hero of Movie: " + hero);
		System.out.println("Heroine of Movie: " + heroine);
		System.out.println("Budget of Movie: " + budget);
		System.out.println("************************");

	}

}
