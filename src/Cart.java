import java.util.ArrayList;
import java.util.List;

public class Cart {
    // fields
    private final List<Product> products;

    // constructors
    public Cart() {
        this.products = new ArrayList<>();
    }

    //methods
    public Cart(List<Product> products) {
        this();
        this.products.addAll(products);
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void removeProduct(Product p) {
        products.remove(p);
    }

    public List<Product> getProducts() { return products; }
}
