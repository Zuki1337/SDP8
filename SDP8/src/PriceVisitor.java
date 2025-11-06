public class PriceVisitor implements PhoneVisitor {
    @Override
    public void visitSmartphone(Smartphone smartphone) {
        System.out.println(smartphone.getBrand() + " " + smartphone.getModel() +
                " price: $" + smartphone.getPrice());
    }

    @Override
    public void visitFeaturePhone(FeaturePhone featurePhone) {
        System.out.println(featurePhone.getBrand() + " " + featurePhone.getModel() +
                " price: $" + featurePhone.getPrice());
    }
}
