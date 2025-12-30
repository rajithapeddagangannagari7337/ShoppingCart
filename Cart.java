public class Cart {
    private Product[] items;
    private int count;

    public Cart(int size) {
        items = new Product[size];
        count = 0;
    }

    public void addProduct(Product product) {
        if (count >= items.length) {
            System.out.println("Cart is full!");
            return;
        }
        items[count++] = product;
        System.out.println("Product added to cart.");
    }

    public void viewCart() {
        if (count == 0) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = 0;
        for (int i = 0; i < count; i++) {
            items[i].displayProduct();
            total += items[i].getFinalPrice();
        }
        System.out.println("Total Cart Value: ₹" + total);
    }

    public void checkout() {
        if (count == 0) {
            System.out.println("Nothing to checkout.");
            return;
        }
        viewCart();
        System.out.println("Checkout successful. Thank you for shopping!");
        count = 0;
    }
}
