package logicalstatements;

import java.util.Scanner;

public class Restaurant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double vegPrice = 0;
        double nonVegPrice = 0;
        double totalCategoryPrice = 0;
        double totalCost = 0;

        String yn;

        System.out.println("Welcome to My Restaurant!!!");

        do {
            System.out.println("\nEnter category (soups/starters/main/drinks/desserts):");
            String category = sc.next();

            switch (category) {

                //  SOUPS
                case "soups" -> {

                    vegPrice = 0;
                    nonVegPrice = 0;

                    System.out.println("Enter type (veg/nonveg):");
                    String type = sc.next();

                    switch (type) {

                        case "veg" -> {
                            String vyn;
                            do {
                                System.out.println("Enter veg soup (broccoli/mushroom/corn):");
                                String item = sc.next();

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();

                                switch (item) {
                                    case "broccoli" -> vegPrice += 250 * qty;
                                    case "mushroom" -> vegPrice += 230 * qty;
                                    case "corn" -> vegPrice += 200 * qty;
                                    default -> System.out.println("Item not available");
                                }

                                System.out.println("Continue veg soups? (y/n)");
                                vyn = sc.next();

                            } while (vyn.equalsIgnoreCase("y"));
                        }

                        case "nonveg" -> {
                            String nvyn;
                            do {
                                System.out.println("Enter non-veg soup (chicken/mutton):");
                                String item = sc.next();

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();

                                switch (item) {
                                    case "chicken" -> nonVegPrice += 280 * qty;
                                    case "mutton" -> nonVegPrice += 300 * qty;
                                    default -> System.out.println("Item not available");
                                }

                                System.out.println("Continue non-veg soups? (y/n)");
                                nvyn = sc.next();

                            } while (nvyn.equalsIgnoreCase("y"));
                        }

                        default -> System.out.println("Invalid type");
                    }

                    totalCategoryPrice = vegPrice + nonVegPrice;
                    totalCost += totalCategoryPrice;

                    System.out.println("Soups total: " + totalCategoryPrice);
                }

                //  STARTERS
                case "starters" -> {

                    vegPrice = 0;
                    nonVegPrice = 0;

                    System.out.println("Enter type (veg/nonveg):");
                    String type = sc.next();

                    switch (type) {

                        case "veg" -> {
                            String vyn;
                            do {
                                System.out.println("Enter veg starter (paneer/gobi/mushroom):");
                                String item = sc.next();

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();

                                switch (item) {
                                    case "paneer" -> vegPrice += 300 * qty;
                                    case "gobi" -> vegPrice += 220 * qty;
                                    case "mushroom" -> vegPrice += 250 * qty;
                                    default -> System.out.println("Item not available");
                                }

                                System.out.println("Continue veg starters? (y/n)");
                                vyn = sc.next();

                            } while (vyn.equalsIgnoreCase("y"));
                        }

                        case "nonveg" -> {
                            String nvyn;
                            do {
                                System.out.println("Enter non-veg starter (chicken/tandoori/fish):");
                                String item = sc.next();

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();

                                switch (item) {
                                    case "chicken" -> nonVegPrice += 350 * qty;
                                    case "tandoori" -> nonVegPrice += 400 * qty;
                                    case "fish" -> nonVegPrice += 380 * qty;
                                    default -> System.out.println("Item not available");
                                }

                                System.out.println("Continue non-veg starters? (y/n)");
                                nvyn = sc.next();

                            } while (nvyn.equalsIgnoreCase("y"));
                        }

                        default -> System.out.println("Invalid type");
                    }

                    totalCategoryPrice = vegPrice + nonVegPrice;
                    totalCost += totalCategoryPrice;

                    System.out.println("Starters total: " + totalCategoryPrice);
                }

                //  MAIN COURSE
                case "main" -> {

                    vegPrice = 0;
                    nonVegPrice = 0;

                    System.out.println("Enter type (veg/nonveg):");
                    String type = sc.next();

                    switch (type) {

                        case "veg" -> {
                            String vyn;
                            do {
                                System.out.println("Enter veg main (vegbiryani/paneerbuttermasala/roti):");
                                String item = sc.next();

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();

                                switch (item) {
                                    case "vegbiryani" -> vegPrice += 200 * qty;
                                    case "paneerbuttermasala" -> vegPrice += 280 * qty;
                                    case "roti" -> vegPrice += 30 * qty;
                                    default -> System.out.println("Item not available");
                                }

                                System.out.println("Continue veg main? (y/n)");
                                vyn = sc.next();

                            } while (vyn.equalsIgnoreCase("y"));
                        }

                        case "nonveg" -> {
                            String nvyn;
                            do {
                                System.out.println("Enter non-veg main (chickenbiryani/muttoncurry/fishcurry):");
                                String item = sc.next();

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();

                                switch (item) {
                                    case "chickenbiryani" -> nonVegPrice += 250 * qty;
                                    case "muttoncurry" -> nonVegPrice += 350 * qty;
                                    case "fishcurry" -> nonVegPrice += 300 * qty;
                                    default -> System.out.println("Item not available");
                                }

                                System.out.println("Continue non-veg main? (y/n)");
                                nvyn = sc.next();

                            } while (nvyn.equalsIgnoreCase("y"));
                        }

                        default -> System.out.println("Invalid type");
                    }

                    totalCategoryPrice = vegPrice + nonVegPrice;
                    totalCost += totalCategoryPrice;

                    System.out.println("Main course total: " + totalCategoryPrice);
                }

                //  DRINKS
                case "drinks" -> {
                    String dYn;
                    double drinksPrice = 0;

                    do {
                        System.out.println("Enter drink (tea/coffee/juice):");
                        String item = sc.next();

                        System.out.println("Enter quantity:");
                        int qty = sc.nextInt();

                        switch (item) {
                            case "tea" -> drinksPrice += 20 * qty;
                            case "coffee" -> drinksPrice += 40 * qty;
                            case "juice" -> drinksPrice += 80 * qty;
                            default -> System.out.println("Item not available");
                        }

                        System.out.println("Continue drinks? (y/n)");
                        dYn = sc.next();

                    } while (dYn.equalsIgnoreCase("y"));

                    totalCost += drinksPrice;
                    System.out.println("Drinks total: " + drinksPrice);
                }

                //  DESSERTS
                case "desserts" -> {
                    String dYn;
                    double dessertsPrice = 0;

                    do {
                        System.out.println("Enter dessert (icecream/cake/gulabjamun):");
                        String item = sc.next();

                        System.out.println("Enter quantity:");
                        int qty = sc.nextInt();

                        switch (item) {
                            case "icecream" -> dessertsPrice += 100 * qty;
                            case "cake" -> dessertsPrice += 120 * qty;
                            case "gulabjamun" -> dessertsPrice += 60 * qty;
                            default -> System.out.println("Item not available");
                        }

                        System.out.println("Continue desserts? (y/n)");
                        dYn = sc.next();

                    } while (dYn.equalsIgnoreCase("y"));

                    totalCost += dessertsPrice;
                    System.out.println("Desserts total: " + dessertsPrice);
                }

                default -> System.out.println("Invalid category");
            }

            System.out.println("\nDo you want to continue categories? (y/n)");
            yn = sc.next();

        } while (yn.equalsIgnoreCase("y"));

        System.out.println("\nFinal Total Bill: " + totalCost);
        sc.close();
    }
}
