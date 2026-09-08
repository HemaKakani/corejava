package logicalstatements;

import java.util.Scanner;

public class NaukriPortal {

//	Start
//	 ↓
//	Check education
//	 ↓
//	Check experience
//	 ↓
//	Check skills
//	 ↓
//	Check salary
//	 ↓
//	Check relocation
//	 ↓
//	Final selection / rejection

	public static void main(String[] args) {
		
		String yn;
		
		Scanner sc = new Scanner(System.in);

		do {
			System.out.println("Welcome to Naukri Job Portal!");

			System.out.println("Enter your name:");
			String name = sc.next();
			System.out.println("Hello!" + name + " " + "Let's begin your job search with more eligibility details");

			System.out.println("Enter your qualification (B.Tech/MCA..etc) :");
			String qual = sc.next();

			System.out.println("Enter your experience in years:");
			int exp = sc.nextInt();

			if ((qual.equalsIgnoreCase("B.Tech")) && (exp >= 1)) {
				System.out.println("Let's continue with your profile");

				System.out.println("Enter your skills:");
				String skills = sc.next();

				if (skills.equalsIgnoreCase("Java") || skills.equalsIgnoreCase("Python")
						|| skills.equalsIgnoreCase("Full stack")) {
					System.out.println("Nice skill set! Proceeding further.");

					System.out.println("Your current salary:");
					double sal = sc.nextDouble();
					System.out.println("Current Salary:" + sal);

					System.out.println("Your expected salary:");
					double salary = sc.nextDouble();

					if (salary <= 700000) {
						System.out.println("Salary expectation is acceptable.");

						System.out.println("Are you ready for relocation to the assigned work location:");
						boolean loc = sc.nextBoolean();

						if (loc) {
							System.out.println("Happy to hear!! Congratulations you are selected");
						} else {
							System.out.println("Sorry! Relocation is madatory");
						}

					} else {
						System.out.println("Salary expectation is not satified with out terms.");
					}

				} else {
					System.out.println("The required skills are not matching.");
				}

			} else {
				System.out.println("Profile not eligible for this job.");
			}

			System.out.println("Do you want to try again? (y/n):");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));
		
		System.out.println("Thank you for your information");

		sc.close();
	}

}

//package logicalstatements;
//
//import java.util.Scanner;
//
//public class Naukri {
//
//    public static void main(String[] args) {
//
//        System.out.println("Welcome to Vcube Naukri Portal");
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter your Name:");
//        String name = sc.nextLine();
//
//        System.out.println("Hello " + name + ", let's check your eligibility!");
//
//        System.out.println("Enter your qualification (BTech/MCA/etc):");
//        String qualification = sc.nextLine();
//
//        System.out.println("Enter your experience (in years):");
//        int exp = sc.nextInt();
//
//        if (qualification.equalsIgnoreCase("BTech") && exp >= 1) {
//
//            System.out.println("Good profile! Moving to next round.");
//
//            System.out.println("Enter your technical skill (Java/Python):");
//            sc.nextLine(); // clear buffer
//            String skill = sc.nextLine();
//
//            if (skill.equalsIgnoreCase("Java") || skill.equalsIgnoreCase("Python")) {
//
//                System.out.println("Nice skill set! Proceeding further.");
//
//                System.out.println("Enter your expected salary:");
//                double expectedSalary = sc.nextDouble();
//
//                if (expectedSalary <= 800000) {
//
//                    System.out.println("Salary expectation is acceptable.");
//
//                    System.out.println("Are you willing to relocate? (true/false):");
//                    boolean relocate = sc.nextBoolean();
//
//                    if (relocate) {
//                        System.out.println("Congratulations! You are selected 🎉");
//                    } else {
//                        System.out.println("Sorry! Relocation is mandatory.");
//                    }
//
//                } else {
//                    System.out.println("Salary expectation too high!");
//                }
//
//            } else {
//                System.out.println("Required skill not matching!");
//            }
//
//        } else {
//            System.out.println("Profile not eligible for this job.");
//        }
//
//        sc.close();
//    }
//}
