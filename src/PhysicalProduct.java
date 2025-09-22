public class PhysicalProduct extends Product{
    private double weight;

    public PhysicalProduct(String name, String brand, int price, int quantity, String description, String category, double weight) {
        super(name, brand, price, quantity, description, category);
        this.weight = weight;
    }

    //methods

    public double getWeight() {
        return weight;
    }


    @Override
    public int getCount() {
        return super.getCount();
    }


    public void setWeight(double weight) {
       this.weight = weight;
    }

    public void getWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void purchase(){
        System.out.println("Purchasing physical product " + getName() + " with weight " + getWeight());
    }
}
