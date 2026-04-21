package labSeatwork8;

public class RestoApp {
    public static void main(String[] args) {
        // 1. Leaves: Create items
        MenuItem classicBurger = new MenuItem("Classic Burger", 250.00);
        MenuItem largeFries = new MenuItem("Large Fries", 85.00);
        MenuItem rootBeer = new MenuItem("Root Beer", 60.00);

        // 2. Sub-Composite: Create meal and add items
        MenuCategory barkadaSoloMeal = new MenuCategory("Barkada Solo Meal");
        barkadaSoloMeal.add(classicBurger);
        barkadaSoloMeal.add(largeFries);
        barkadaSoloMeal.add(rootBeer);

        // 3. Leaf: Create sundae
        MenuItem vanillaSundae = new MenuItem("Vanilla Sundae", 45.00);

        // 4. Top-Composite: Create main menu and add sub-composites/leaves
        MenuCategory mainMenu = new MenuCategory("Main Menu");
        mainMenu.add(barkadaSoloMeal);
        mainMenu.add(vanillaSundae);

        // 5. Test: Call print() and getPrice() on the Main Menu
        mainMenu.print();
        System.out.println("\n==============================");
        System.out.printf("Total Menu Value: \u20B1%.2f\n", mainMenu.getPrice());
    }
}