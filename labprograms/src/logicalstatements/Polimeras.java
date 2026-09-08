package logicalstatements;

import java.util.Scanner;

public class Polimeras {

	public static void main(String[] args) {
		System.out.println("Welcome to Polimeras!");

		String yn = "";
		Scanner sc = new Scanner(System.in);

		double totalCost = 0;

		do {

			System.out.println("Enter the category:");
			String cate = sc.next();

			switch (cate) {

			case "fruits" -> {

				String fyn = "";
				double totalFruitsPrice = 0;

				do {

					System.out.println("It's fruits category.");
					System.out.println("Enter the fruits you wish to purchase:");
					String frut = sc.next();

					System.out.println("Enter the quantity:");
					int quantity = sc.nextInt();

					switch (frut) {

					case "mng" -> {
						System.out.println("Mango per Kg is 160 rs");
						double mngPrice = 160 * quantity;
						totalFruitsPrice = totalFruitsPrice + mngPrice;
					}

					case "apl" -> {
						System.out.println("Apple per Kg is 200 rs");
						double aplPrice = 200 * quantity;
						totalFruitsPrice = totalFruitsPrice + aplPrice;
					}

					case "ban" -> {
						System.out.println("Banana per dozen is 60 rs");
						double banPrice = 60 * quantity;
						totalFruitsPrice = totalFruitsPrice + banPrice;
					}

					case "org" -> {
						System.out.println("Orange per Kg is 120 rs");
						double orgPrice = 120 * quantity;
						totalFruitsPrice = totalFruitsPrice + orgPrice;
					}

					case "grp" -> {
						System.out.println("Grapes per Kg is 90 rs");
						double grpPrice = 90 * quantity;
						totalFruitsPrice = totalFruitsPrice + grpPrice;
					}

					default -> System.out.println("Entered item not available");

					}

					System.out.println("Do you want to Continue?Click Y for yes and N for no");
					fyn = sc.next();
				} while (fyn.equalsIgnoreCase("y"));

				System.out.println("Your total fruits cost is:" + totalFruitsPrice);
				totalCost = totalCost + totalFruitsPrice;
				System.out.println("Exit from 'Fruits' category!");

			}

			case "vegetables" -> {

				String vyn = "";
				double totalVegetablesPrice = 0;

				do {

					System.out.println("It's vegetables category.");
					System.out.println("Enter the vegetables you wish to purchase:");
					String vege = sc.next();

					System.out.println("Enter the quantity:");
					int quantity = sc.nextInt();

					switch (vege) {

					case "pot" -> {
						System.out.println("Potato per Kg is 30 rs");
						double potPrice = 30 * quantity;
						totalVegetablesPrice = totalVegetablesPrice + potPrice;
					}

					case "tom" -> {
						System.out.println("Tomato per Kg is 40 rs");
						double tomPrice = 40 * quantity;
						totalVegetablesPrice = totalVegetablesPrice + tomPrice;
					}

					case "oni" -> {
						System.out.println("Onion per Kg is 35 rs");
						double oniPrice = 35 * quantity;
						totalVegetablesPrice = totalVegetablesPrice + oniPrice;
					}

					case "car" -> {
						System.out.println("Carrot per Kg is 50 rs");
						double carPrice = 50 * quantity;
						totalVegetablesPrice = totalVegetablesPrice + carPrice;
					}

					case "cab" -> {
						System.out.println("Cabbage per Kg is 25 rs");
						double cabPrice = 25 * quantity;
						totalVegetablesPrice = totalVegetablesPrice + cabPrice;
					}

					default -> System.out.println("Entered item not available");

					}
					System.out.println("Do you want to Continue?Click Y for yes and N for no");
					vyn = sc.next();

				} while (vyn.equalsIgnoreCase("y"));

				System.out.println("Your total Vegetables cost is:" + totalVegetablesPrice);
				totalCost = totalCost + totalVegetablesPrice;
				System.out.println("Exit from 'Vegetables' category!");
			}

			case "dryfruits" -> {

				String dfyn = "";
				double totalDryfruitsPrice = 0;

				do {

					System.out.println("It's dryfruits category.");
					System.out.println("Enter the dryfruits you wish to purchase:");
					String dryF = sc.next();

					System.out.println("Enter the quantity:");
					int quantity = sc.nextInt();

					switch (dryF) {

					case "alm" -> {
						System.out.println("Almonds per Kg is 800 rs");
						double almPrice = 800 * quantity;
						totalDryfruitsPrice = totalDryfruitsPrice + almPrice;
					}

					case "cas" -> {
						System.out.println("Cashew per Kg is 900 rs");
						double casPrice = 900 * quantity;
						totalDryfruitsPrice = totalDryfruitsPrice + casPrice;
					}

					case "wal" -> {
						System.out.println("Walnuts per Kg is 1000 rs");
						double walPrice = 1000 * quantity;
						totalDryfruitsPrice = totalDryfruitsPrice + walPrice;
					}

					case "pis" -> {
						System.out.println("Pistachios per Kg is 1200 rs");
						double pisPrice = 1200 * quantity;
						totalDryfruitsPrice = totalDryfruitsPrice + pisPrice;
					}

					case "fig" -> {
						System.out.println("Dry Figs per Kg is 700 rs");
						double figPrice = 700 * quantity;
						totalDryfruitsPrice = totalDryfruitsPrice + figPrice;
					}

					default -> System.out.println("Entered item not available");

					}
					System.out.println("Do you want to Continue?Click Y for yes and N for no");
					dfyn = sc.next();

				} while (dfyn.equalsIgnoreCase("y"));

				System.out.println("Your total Dryfruits cost is:" + totalDryfruitsPrice);
				totalCost = totalCost + totalDryfruitsPrice;
				System.out.println("Exit from 'Dryfruits' category!");
			}

			case "seeds" -> {
				String syn = "";
				double totalSeedsPrice = 0;

				do {

					System.out.println("It's seeds category.");
					System.out.println("Enter the seeds you wish to purchase:");
					String seed = sc.next();

					System.out.println("Enter the quantity:");
					int quantity = sc.nextInt();

					switch (seed) {

					case "chi" -> {
						System.out.println("Chia seeds per Kg is 500 rs");
						double chiPrice = 500 * quantity;
						totalSeedsPrice = totalSeedsPrice + chiPrice;
					}

					case "flx" -> {
						System.out.println("Flax seeds per Kg is 300 rs");
						double flxPrice = 300 * quantity;
						totalSeedsPrice = totalSeedsPrice + flxPrice;
					}

					case "sun" -> {
						System.out.println("Sunflower seeds per Kg is 200 rs");
						double sunPrice = 200 * quantity;
						totalSeedsPrice = totalSeedsPrice + sunPrice;
					}

					case "pump" -> {
						System.out.println("Pumpkin seeds per Kg is 400 rs");
						double pumpPrice = 400 * quantity;
						totalSeedsPrice = totalSeedsPrice + pumpPrice;
					}

					case "ses" -> {
						System.out.println("Sesame seeds per Kg is 250 rs");
						double sesPrice = 250 * quantity;
						totalSeedsPrice = totalSeedsPrice + sesPrice;
					}

					default -> System.out.println("Entered item not available");

					}
					System.out.println("Do you want to Continue?Click Y for yes and N for no");
					syn = sc.next();

				} while (syn.equalsIgnoreCase("y"));

				System.out.println("Your total Seeds cost is:" + totalSeedsPrice);
				totalCost = totalCost + totalSeedsPrice;
				System.out.println("Exit from 'Seeds' category!");
			}

			default -> System.out.println("Sorry!!Entered category is unavailable");
			}

			System.out.println("Do you want to continue with any of the category? Click Y for yes and N for no.");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));

		System.out.println("Your total invoice:" + totalCost);
		System.out.println("Thank you for shopping at Polimeras. Have a nice day!");

		sc.close();
	}
}
