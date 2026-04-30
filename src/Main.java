import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Phone", 300, 5));
        products.add(new Product("Laptop", 800, 3));
        products.add(new Product("Headphones", 100, 10));

        User user = new User("Kuanysh");

        while (true) {
            System.out.println("\n1. Show products");
            System.out.println("2. Add to cart");
            System.out.println("3. Show cart");
            System.out.println("4. Buy");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                for (int i = 0; i < products.size(); i++) {
                    System.out.println(i + ": " + products.get(i));
                }
            }

            else if (choice == 2) {
                System.out.print("Enter product index: ");
                int index = sc.nextInt();

                if (index >= 0 && index < products.size()) {
                    Product p = products.get(index);

                    if (p.getQuantity() > 0) {
                        user.getCart().addProduct(p);
                        p.reduceQuantity(1);
                        System.out.println("Added to cart");
                    } else {
                        System.out.println("Out of stock");
                    }
                }
            }

            else if (choice == 3) {
                user.getCart().showCart();
            }

            else if (choice == 4) {
                System.out.println("Purchase completed");
                break;
            }

            else if (choice == 0) {
                break;
            }
        }
    }
}