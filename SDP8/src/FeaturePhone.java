public class FeaturePhone implements Phone {
    private String brand;
    private String model;
    private double price;

    public FeaturePhone(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public double getPrice() { return price; }

    @Override
    public String getBrand() { return brand; }

    @Override
    public String getModel() { return model; }

    @Override
    public void accept(PhoneVisitor visitor) {
        visitor.visitFeaturePhone(this);
    }
}
