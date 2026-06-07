import java.util.*;

class Food {
    String name;
    int price;

    Food(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

public class group6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Food> menu = new ArrayList<>();
        ArrayList<Food> order = new ArrayList<>();

        // Menu
        menu.add(new Food("Beef Noodles", 120));
        menu.add(new Food("Chicken Rice", 100));
        menu.add(new Food("Bubble Tea", 60));
        menu.add(new Food("French Fries", 50));

        int choice;

        do {
            System.out.println("\n=============================");
            System.out.println("     SmartMenu System");
            System.out.println("=============================");
            System.out.println("1. Show Menu");
            System.out.println("2. Order Food");
            System.out.println("3. View Order");
            System.out.println("4. Calculate Total");
            System.out.println("5. Search Food 🔍");
            System.out.println("6. Sort by Price 💰");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                // Show Menu
                case 1:
                    System.out.println("\n====== MENU ======");
                    for (int i = 0; i < menu.size(); i++) {
                        System.out.println((i + 1) + ". " + menu.get(i).name + " $" + menu.get(i).price);
                    }
                    break;

                // Order Food
                case 2:
                    int foodChoice;
                    System.out.println("\nEnter food number (0 to finish):");

                    do {
                        for (int i = 0; i < menu.size(); i++) {
                            System.out.println((i + 1) + ". " + menu.get(i).name);
                        }

                        System.out.print("Select: ");
                        foodChoice = sc.nextInt();

                        if (foodChoice >= 1 && foodChoice <= menu.size()) {
                            order.add(menu.get(foodChoice - 1));
                            System.out.println("Added: " + menu.get(foodChoice - 1).name);
                        }

                    } while (foodChoice != 0);

                    System.out.println("Order completed!");
                    break;

                // View Order
                case 3:
                    System.out.println("\n====== ORDER ======");
                    if (order.size() == 0) {
                        System.out.println("No items ordered.");
                    } else {
                        for (Food f : order) {
                            System.out.println(f.name + " $" + f.price);
                        }
                    }
                    break;

                // Total
                case 4:
                    int total = 0;
                    for (Food f : order) {
                        total += f.price;
                    }
                    System.out.println("\nTotal: $" + total);
                    break;

                // 🔍 Search Function
                case 5:
                    System.out.print("\nEnter keyword to search: ");
                    String keyword = sc.nextLine();

                    boolean found = false;
                    for (Food f : menu) {
                        if (f.name.toLowerCase().contains(keyword.toLowerCase())) {
                            System.out.println("Found: " + f.name + " $" + f.price);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No matching food found.");
                    }
                    break;

                // 💰 Sorting Function
                case 6:
                    Collections.sort(menu, new Comparator<Food>() {
                        public int compare(Food a, Food b) {
                            return a.price - b.price; // low → high
                        }
                    });

                    System.out.println("\nMenu sorted by price (Low → High):");
                    for (Food f : menu) {
                        System.out.println(f.name + " $" + f.price);
                    }
                    break;

                case 7:
                    System.out.println("Exit System");
                    break;

                default:
                    System.out.println("Invalid input!");
            }

        } while (choice != 7);

        sc.close();
    }
}
