public class Clothing extends Product {

    public Clothing(int id, String name, double price, int quantity) {
        super(id, name, price, quantity);
    }

    @Override
    public double getFinalPrice() {
        double discount = getPrice() * 0.10;
        return (getPrice() - discount) * getQuantity();
    }
}
