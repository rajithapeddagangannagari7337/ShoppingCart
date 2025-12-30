import java.util.Scanner;

public class ShoppingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart(10);

        while (true) {
            try {
                System.out.println("==== ONLINE SHOPPING CART ====");
                System.out.println("1. Add Electronics");
                System.out.println("2. Add Clothing");
                System.out.println("3. View Cart");
                System.out.println("4. Checkout");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        cart.addProduct(new Electronics(101, "Laptop", 50000, 1));
                        break;

                    case 2:
                        cart.addProduct(new Clothing(201, "T-Shirt", 1000, 2));
                        break;

                    case 3:
                        cart.viewCart();
                        break;

                    case 4:
                        cart.checkout();
                        break;

                    case 5:
                        System.out.println("Exiting application...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();
            }
        }
    }
}
