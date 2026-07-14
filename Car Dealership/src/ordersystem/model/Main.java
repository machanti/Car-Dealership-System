package ordersystem.model;

import merchandise.DieselTruck;
import merchandise.ElectricCar;
import merchandise.GasTruck;
import merchandise.HybridCar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Item> inventory = createInventory();
        List<Order> orders = new ArrayList<>();

        boolean running = true;

        System.out.println("Welcome to the Vehicle Order Processing System!");

        while (running) {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Create Delivery Order");
            System.out.println("2. Create Takeout Order");
            System.out.println("3. Stop and Display Orders");

            int choice = getIntInput(scanner, "Enter choice: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter delivery address: ");
                    String address = scanner.nextLine();

                    Order deliveryOrder = new DeliveryOrder(address);
                    addItemsToOrder(scanner, deliveryOrder, inventory);
                    orders.add(deliveryOrder);

                    System.out.println("Delivery order created.");
                    break;

                case 2:
                    Order takeoutOrder = new TakeoutOrder();
                    addItemsToOrder(scanner, takeoutOrder, inventory);
                    orders.add(takeoutOrder);

                    System.out.println("Takeout order created.");
                    break;

                case 3:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    break;
            }
        }

        displayAllOrders(orders);

        scanner.close();
    }

    public static List<Item> createInventory() {
        List<Item> inventory = new ArrayList<>();

        inventory.add(new Item(
                new ElectricCar("Tesla", "Model 3", 75),
                38990.00,
                3
        ));

        inventory.add(new Item(
                new HybridCar("Toyota", "Prius", 11, 2, 87),
                28500.00,
                4
        ));

        inventory.add(new Item(
                new GasTruck("Ford", "F-150", 50, 87),
                42000.00,
                2
        ));

        inventory.add(new Item(
                new DieselTruck("Ram", "2500", 50, 50),
                61000.00,
                2
        ));

        return inventory;
    }

    public static void displayInventory(List<Item> inventory) {
        System.out.println("\nAvailable Inventory:");

        for (int i = 0; i < inventory.size(); i++) {
            Item item = inventory.get(i);

            System.out.println((i + 1) + ". " + item.getDetails());
        }
    }

    public static void addItemsToOrder(Scanner scanner, Order order, List<Item> inventory) {
        boolean addingItems = true;

        while (addingItems) {
            displayInventory(inventory);

            int itemChoice = getIntInput(scanner, "\nChoose an item number to add to the order: ");

            if (itemChoice < 1 || itemChoice > inventory.size()) {
                System.out.println("Invalid item choice.");
                continue;
            }

            Item inventoryItem = inventory.get(itemChoice - 1);

            if (inventoryItem.getQuantity() <= 0) {
                System.out.println("Sorry, that item is out of stock.");
                continue;
            }

            int quantity = getIntInput(scanner, "Enter quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
                continue;
            }

            if (quantity > inventoryItem.getQuantity()) {
                System.out.println("Not enough inventory available.");
                System.out.println("Available quantity: " + inventoryItem.getQuantity());
                continue;
            }

            Item orderItem = new Item(
                    inventoryItem.getVehicle(),
                    inventoryItem.getPrice(),
                    quantity
            );

            order.addItem(orderItem);

            inventoryItem.setQuantity(inventoryItem.getQuantity() - quantity);

            System.out.println("Item added to order.");

            System.out.println("\nWould you like to add another item?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            int again = getIntInput(scanner, "Enter choice: ");

            if (again != 1) {
                addingItems = false;
            }
        }
    }

    public static int getIntInput(Scanner scanner, String prompt) {
        int number;

        while (true) {
            try {
                System.out.print(prompt);
                number = Integer.parseInt(scanner.nextLine());
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static void displayAllOrders(List<Order> orders) {
        System.out.println("\n========== CREATED ORDERS ==========");

        if (orders.isEmpty()) {
            System.out.println("No orders were created.");
            return;
        }

        for (int i = 0; i < orders.size(); i++) {
            System.out.println("\nOrder #" + (i + 1));
            System.out.println(orders.get(i).toString());
        }
    }
}