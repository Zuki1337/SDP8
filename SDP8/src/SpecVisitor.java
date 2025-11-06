public class SpecVisitor implements PhoneVisitor {
    @Override
    public void visitSmartphone(Smartphone smartphone) {
        System.out.println("Smartphone Specs → " + smartphone.getBrand() + " " +
                smartphone.getModel() + ", OS: " + smartphone.getOs());
    }

    @Override
    public void visitFeaturePhone(FeaturePhone featurePhone) {
        System.out.println("Feature Phone Specs → " + featurePhone.getBrand() + " " +
                featurePhone.getModel() + " (Basic device)");
    }
}
