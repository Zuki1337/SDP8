public class Smartphone implements Phone {
    private String brand;
    private String model;
    private double price;
    private String os;

    public Smartphone(String brand, String model, double price, String os) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.os = os;
    }

    public double getPrice() { return price; }
    public String getOs() { return os; }

    @Override
    public String getBrand() { return brand; }

    @Override
    public String getModel() { return model; }

    @Override
    public void accept(PhoneVisitor visitor) {
        visitor.visitSmartphone(this);
    }
}
