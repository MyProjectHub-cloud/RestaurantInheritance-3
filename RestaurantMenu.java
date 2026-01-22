package menu;

import model.*;
import exception.InvalidInputException;
import java.util.ArrayList;
import java.util.Scanner;

public class RestaurantMenu implements Menu {
    private ArrayList<Staff> allStaff;
    private ArrayList<MenuItem> allMenuItems;
    private Scanner scanner;

    public RestaurantMenu() {
        this.allStaff = new ArrayList<>();
        this.allMenuItems = new ArrayList<>();
        this.scanner = new Scanner(System.in);

        
        try {
            allStaff.add(new Chef(2001, "Murat", 600000, 12, "Kazakh Cuisine"));
            allStaff.add(new Waiter(3001, "Dana", 300000, 4, 95));

            allMenuItems.add(new MenuItem("Beshbarmak", 2500, "Main Course"));
            allMenuItems.add(new MenuItem("Baursak", 500, "Dessert"));
            allMenuItems.add(new MenuItem("Kumys", 800, "Beverage"));
        } catch (IllegalArgumentException e) {
            System.out.println("Error initializing test data: " + e.getMessage());
        }
    }

    @Override
    public void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("  RESTAURANT MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Chef");
        System.out.println("2. Add Waiter");
        System.out.println("3. View All Staff");
        System.out.println("4. View Chefs Only");
        System.out.println("5. View Waiters Only");
        System.out.println("6. Make All Staff Work (Polymorphism)");
        System.out.println("7. Add Menu Item");
        System.out.println("8. View All Menu Items");
        System.out.println("9. Cook Menu Item");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        addChef();
                        break;
                    case 2:
                        addWaiter();
                        break;
                    case 3:
                        viewAllStaff();
                        break;
                    case 4:
                        viewChefs();
                        break;
                    case 5:
                        viewWaiters();
                        break;
                    case 6:
                        demonstratePolymorphism();
                        break;
                    case 7:
                        addMenuItem();
                        break;
                    case 8:
                        viewAllMenuItems();
                        break;
                    case 9:
                        cookMenuItem();
                        break;
                    case 0:
                        running = false;
                        System.out.println("\nThank you for using Restaurant Management System!");
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("❌ Invalid choice! Please select 0-9.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("❌ Error: Please enter a valid number!");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private void addChef() {
        try {
            System.out.println("\n--- Add Chef ---");

            System.out.print("Enter Chef ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Salary (KZT): ");
            double salary = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Experience (years): ");
            int experience = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Specialization: ");
            String specialization = scanner.nextLine();

            Chef chef = new Chef(id, name, salary, experience, specialization);
            allStaff.add(chef);
            System.out.println("✅ Chef added successfully!");

        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ Error: Invalid input type!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation Error: " + e.getMessage());
        }
    }

    private void addWaiter() {
        try {
            System.out.println("\n--- Add Waiter ---");

            System.out.print("Enter Waiter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Salary (KZT): ");
            double salary = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Experience (years): ");
            int experience = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Tables Served: ");
            int tablesServed = scanner.nextInt();
            scanner.nextLine();

            Waiter waiter = new Waiter(id, name, salary, experience, tablesServed);
            allStaff.add(waiter);
            System.out.println("✅ Waiter added successfully!");

        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ Error: Invalid input type!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation Error: " + e.getMessage());
        }
    }

    private void viewAllStaff() {
        System.out.println("\n========================================");
        System.out.println("         ALL STAFF MEMBERS");
        System.out.println("========================================");

        if (allStaff.isEmpty()) {
            System.out.println("No staff members found.");
            return;
        }

        for (int i = 0; i < allStaff.size(); i++) {
            Staff s = allStaff.get(i);
            System.out.print((i + 1) + ". ");

            if (s instanceof Chef) {
                System.out.print("[CHEF] ");
                Chef chef = (Chef) s;
                if (chef.isMasterChef()) {
                    System.out.print("⭐ MASTER CHEF ⭐ ");
                }
            } else if (s instanceof Waiter) {
                System.out.print("[WAITER] ");
                Waiter waiter = (Waiter) s;
                if (waiter.isTopWaiter()) {
                    System.out.print("⭐ TOP WAITER ⭐ ");
                }
            }

            System.out.println(s.toString());
        }
    }

    private void viewChefs() {
        System.out.println("\n========================================");
        System.out.println("           CHEFS ONLY");
        System.out.println("========================================");

        boolean foundChef = false;

        for (Staff s : allStaff) {
            if (s instanceof Chef) {
                Chef chef = (Chef) s;
                System.out.println(chef.toString());
                System.out.println("  Specialization: " + chef.getSpecialization());
                if (chef.isMasterChef()) {
                    System.out.println("  ⭐ MASTER CHEF (10+ years experience)");
                }
                System.out.println();
                foundChef = true;
            }
        }

        if (!foundChef) {
            System.out.println("No chefs found.");
        }
    }

    private void viewWaiters() {
        System.out.println("\n========================================");
        System.out.println("          WAITERS ONLY");
        System.out.println("========================================");

        boolean foundWaiter = false;

        for (Staff s : allStaff) {
            if (s instanceof Waiter) {
                Waiter waiter = (Waiter) s;
                System.out.println(waiter.toString());
                System.out.println("  Tables Served: " + waiter.getTablesServed());
                if (waiter.isTopWaiter()) {
                    System.out.println("  ⭐ TOP WAITER (100+ tables & 3+ years)");
                }
                System.out.println();
                foundWaiter = true;
            }
        }

        if (!foundWaiter) {
            System.out.println("No waiters found.");
        }
    }

    private void demonstratePolymorphism() {
        System.out.println("\n========================================");
        System.out.println("    POLYMORPHISM: All Staff Working");
        System.out.println("========================================");

        if (allStaff.isEmpty()) {
            System.out.println("No staff members to demonstrate.");
            return;
        }

        for (Staff s : allStaff) {
            s.work();
        }

        System.out.println("\n✅ As you can see, same method (work()) but different behavior!");
        System.out.println("This is POLYMORPHISM in action!");
    }

    private void addMenuItem() {
        try {
            System.out.println("\n--- Add Menu Item ---");

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Price (KZT): ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Category: ");
            String category = scanner.nextLine();

            MenuItem item = new MenuItem(name, price, category);
            allMenuItems.add(item);
            System.out.println("✅ Menu item added successfully!");

        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ Error: Invalid input type!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation Error: " + e.getMessage());
        }
    }

    private void viewAllMenuItems() {
        System.out.println("\n========================================");
        System.out.println("          RESTAURANT MENU");
        System.out.println("========================================");

        if (allMenuItems.isEmpty()) {
            System.out.println("No menu items found.");
            return;
        }

        for (int i = 0; i < allMenuItems.size(); i++) {
            System.out.println((i + 1) + ". " + allMenuItems.get(i).toString());
        }
    }

    private void cookMenuItem() {
        System.out.println("\n--- Cook Menu Item ---");

        if (allMenuItems.isEmpty()) {
            System.out.println("❌ No menu items available to cook!");
            return;
        }

        System.out.println("Available items:");
        for (int i = 0; i < allMenuItems.size(); i++) {
            System.out.println((i + 1) + ". " + allMenuItems.get(i).getName());
        }

        try {
            System.out.print("Select item number to cook: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > allMenuItems.size()) {
                throw new InvalidInputException("Invalid item number!");
            }

            MenuItem item = allMenuItems.get(choice - 1);
            item.cook();
            System.out.println("Recipe: " + item.getRecipe());

        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ Error: Please enter a valid number!");
            scanner.nextLine();
        } catch (InvalidInputException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}