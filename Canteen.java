import java.util.Scanner;

public class Canteen {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double totalAmount = 0;
        double totalSubtotal = 0;
        double totalDiscount = 0;
        int totalItems = 0;

        while (true) {

            double price = 0;
            double discount = 0;

            System.out.println("\n===== CANTEEN MENU =====");
            System.out.println("1. Burger \t- $90");
            System.out.println("2. Pizza \t- $100");
            System.out.println("3. Pasta \t- $80");
            System.out.println("4. Donuts \t- $50");
            System.out.println("5. Iced Tea \t- $30");

            System.out.print("\nEnter your order: ");
            int order = input.nextInt();

            if (order < 1 || order > 5) {
                System.out.println("Invalid order. PLease enter a valid item and quantity.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

            if (quantity < 1 || quantity > 10) {
                System.out.println("Invalid quantity.");
                continue;
            }

            System.out.print("Are you a student? (Y/N): ");
            String student = input.next();
            
            switch (order) {
                case 1:
                    price = 90;
                    break;

                case 2:
                    price = 100;
                    break;

                case 3:
                    price = 80;
                    break;

                case 4:
                    price = 50;
                    break;

                case 5:
                    price = 30;
                    break;
            }

            double subtotal = price * quantity;

            if (student.equalsIgnoreCase("Y") && subtotal >= 500) {
                discount = subtotal * 0.15;
            }
            else if (student.equalsIgnoreCase("Y")) {
                discount = subtotal * 0.10;
            }
            else if (subtotal >= 500) {
                discount = subtotal * 0.05;
            }
            else {
                discount = 0;
            }

            double total = subtotal - discount;

            System.out.println("\nQuantity: " + quantity);
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("Discount: $" + discount);
            System.out.println("Total: $" + total);

            totalSubtotal += subtotal;
            totalDiscount += discount;
            totalAmount += total;
            totalItems += quantity;

            System.out.print("\nDo you want to order again? (Y/N): ");
            String choice = input.next();

            if (choice.equalsIgnoreCase("N")) {
                break;
            }
        }

        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println("Total items: " + totalItems);
        System.out.println("Total before discount: $" + totalSubtotal);
        System.out.println("Total discount: $" + totalDiscount);
        System.out.println("Final amount: $" + totalAmount);

        System.out.println("\nThank you for ordering!");

        input.close();
    }
}