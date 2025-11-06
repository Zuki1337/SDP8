public interface Phone {
    void accept(PhoneVisitor visitor);
    String getBrand();
    String getModel();
}
