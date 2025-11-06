public class Main {
    public static void main(String[] args) {
        Phone phone1 = new Smartphone("Apple", "iPhone 15", 999.99, "iOS");
        Phone phone2 = new FeaturePhone("Nokia", "3310", 59.99);

        PhoneVisitor priceVisitor = new PriceVisitor();
        PhoneVisitor specVisitor = new SpecVisitor();

        System.out.println(" Visiting phones with PriceVisitor:");
        phone1.accept(priceVisitor);
        phone2.accept(priceVisitor);

        System.out.println("\n Visiting phones with SpecVisitor:");
        phone1.accept(specVisitor);
        phone2.accept(specVisitor);
    }
}
