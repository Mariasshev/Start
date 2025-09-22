public class DigitalProduct extends Product {

    private int licenseNumber;

    public DigitalProduct(String name, String brand, int price, int quantity, String description, String category, int licenseNumber) {
        super(name, brand, price, quantity, description, category);
        this.licenseNumber = licenseNumber;
    }

    @Override
    public void purchase() {
        System.out.println("DigitalProduct is purchasing");
    }

    public  int getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(int licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
}
