import java.util.Scanner;

public class FoodManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("      FOOD MANAGEMENT SYSTEM");
        System.out.println("======================================");

        System.out.print("Enter number of food items: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] food = new String[n];
        int[] price = new int[n];
        int[] stock = new int[n];
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Details for Food Item " + (i + 1));

            System.out.print("Enter food name: ");
            food[i] = sc.nextLine();

            System.out.print("Enter price: ");
            price[i] = sc.nextInt();

            System.out.print("Enter stock quantity: ");
            stock[i] = sc.nextInt();

            sc.nextLine();
        }

        int choice;
        int grandTotal = 0;

        do {

            System.out.println("\n======================================");
            System.out.println("              MAIN MENU");
            System.out.println("======================================");
            System.out.println("1. Display Food Menu");
            System.out.println("2. Search Food Item");
            System.out.println("3. Order Food");
            System.out.println("4. Update Food Price");
            System.out.println("5. Display Stock Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n---------- FOOD MENU ----------");

                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + ". "
                                + food[i]
                                + " | Price: Rs." + price[i]
                                + " | Stock: " + stock[i]);
                    }

                    break;

                case 2:

                    System.out.print("\nEnter food name to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < n; i++) {

                        if (food[i].equalsIgnoreCase(search)) {

                            System.out.println("\nFood Item Found!");
                            System.out.println("Food Name : " + food[i]);
                            System.out.println("Price     : Rs." + price[i]);
                            System.out.println("Stock     : " + stock[i]);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Food item not available.");
                    }

                    break;

                case 3:

                    System.out.println("\n---------- ORDER FOOD ----------");

                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + ". "
                                + food[i]
                                + " - Rs." + price[i]);
                    }

                    System.out.print("Enter item number: ");
                    int item = sc.nextInt();

                    if (item < 1 || item > n) {
                        System.out.println("Invalid item number.");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity <= 0) {
                        System.out.println("Invalid quantity.");
                        break;
                    }

                    if (quantity > stock[item - 1]) {
                        System.out.println("Insufficient stock available.");
                    } else {

                        int total = price[item - 1] * quantity;

                        stock[item - 1] = stock[item - 1] - quantity;

                        grandTotal = grandTotal + total;

                        System.out.println("\nOrder Successful!");
                        System.out.println("Food Item : " + food[item - 1]);
                        System.out.println("Quantity  : " + quantity);
                        System.out.println("Total Bill: Rs." + total);
                    }

                    break;

                case 4:

                    System.out.println("\n---------- UPDATE PRICE ----------");

                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + ". "
                                + food[i]
                                + " - Rs." + price[i]);
                    }

                    System.out.print("Enter item number to update price: ");
                    int update = sc.nextInt();

                    if (update < 1 || update > n) {
                        System.out.println("Invalid item number.");
                    } else {

                        System.out.print("Enter new price: ");
                        int newPrice = sc.nextInt();

                        price[update - 1] = newPrice;

                        System.out.println("Price updated successfully.");
                    }

                    break;

                case 5:

                    System.out.println("\n---------- STOCK DETAILS ----------");

                    for (int i = 0; i < n; i++) {

                        System.out.println("Food Name : " + food[i]);
                        System.out.println("Available Stock : " + stock[i]);

                        if (stock[i] <= 5) {
                            System.out.println("Low Stock Warning!");
                        }

                        System.out.println();
                    }

                    break;

                case 6:

                    System.out.println("\n======================================");
                    System.out.println("       THANK YOU FOR USING");
                    System.out.println("      FOOD MANAGEMENT SYSTEM");
                    System.out.println("======================================");

                    System.out.println("Grand Total Sales: Rs." + grandTotal);

                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
