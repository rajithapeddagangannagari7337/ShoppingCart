public abstract class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    protected double getPrice() {
        return price;
    }

    public abstract double getFinalPrice();

    public void displayProduct() {
        System.out.println(id + " | " + name + " | Qty: " + quantity +
                " | Final Price: ₹" + getFinalPrice());
    }
}
