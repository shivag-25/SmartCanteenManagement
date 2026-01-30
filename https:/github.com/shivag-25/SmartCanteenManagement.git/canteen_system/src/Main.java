import service.FoodItemService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FoodItemService service = new FoodItemService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SMART CANTEEN MENU =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. Update Food Item");
            System.out.println("3. View All Food Items");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    System.out.print("Is available (true/false): ");
                    boolean available = sc.nextBoolean();
                    if (service.addFoodItem(name, price, available)) {
                        System.out.println("Food item added successfully!");
                    } else {
                        System.out.println("Failed to add food item.");
                    }
                }
                case 2 -> {
                    System.out.print("Enter food item ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new price: ");
                    double price = sc.nextDouble();
                    System.out.print("Is available (true/false): ");
                    boolean available = sc.nextBoolean();
                    if (service.updateFoodItem(id, price, available)) {
                        System.out.println("Food item updated successfully!");
                    } else {
                        System.out.println("Failed to update food item.");
                    }
                }
                case 3 -> service.viewAllItems();
                case 0 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
