public class Electronics extends Product {

    public Electronics(int id, String name, double price, int quantity) {
        super(id, name, price, quantity);
    }
    @Override
    public double getFinalPrice() {
        double tax = getPrice() * 0.18;
        return (getPrice() + tax) * getQuantity();
    }
}
