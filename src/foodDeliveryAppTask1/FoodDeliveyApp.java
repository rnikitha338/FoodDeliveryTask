package foodDeliveryAppTask1;

import java.util.Scanner;

public class FoodDeliveyApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Take Initial User Input
        System.out.println("--- Initialize System ---");
        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // Clear buffer
        
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        
        System.out.print("Enter Discount %: ");
        double disc = sc.nextDouble();

        // 2. Instantiate Objects
        PremiumCustomer pc = new PremiumCustomer(id, name, address, disc);
        DeliveryPartner dp = new DeliveryPartner(101, "Rider_Alpha", "Bike");
        Admin admin = new Admin(1, "Admin_Main");

        // 3. Menu Loop
        int choice;
        do {
            System.out.println("\n--- Food Delivery Menu ---");
            System.out.println("1. Show Customer Details");
            System.out.println("2. Calculate Bill");
            System.out.println("3. Deliver Order");
            System.out.println("4. Admin Add User");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    pc.showCustomerDetails();
                    break;
                case 2:
                    System.out.print("Enter Bill Amount: ");
                    double bill = sc.nextDouble();
                    pc.calculateBill(bill);
                    break;
                case 3:
                    dp.deliverOrder();
                    break;
                case 4:
                    admin.addUser();
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        } while (choice != 5);

        sc.close();
    }
}
