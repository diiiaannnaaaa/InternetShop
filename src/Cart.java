import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> items = new ArrayList<>();

    public void addProduct(Product product) {
        items.add(product);
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        double total = 0;

        for (Product p : items) {
            System.out.println(p);
            total += p.getPrice();
        }

        System.out.println("Total: " + total);
    }
}