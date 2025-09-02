import java.util.ArrayList;
import java.util.List;

public class User {
    private static int counter = 1;
    private int id;
    private String name;
    private String email;
    private String password;
    private List<Cart> carts;

    public User() {
        this("Unknown", "empty", "empty");
    }

    public User(String name) {
        this(name, "empty", "empty");
    }

    public User(String name, String email, String password) {
        this.id = counter++;
        this.name = name;
        this.email = email;
        this.password = password;
        this.carts = new ArrayList<>();
    }

    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<Cart> getCarts() { return carts; }
    public void setCarts(List<Cart> carts) { this.carts = carts; }

    public void addCart(Cart cart) { this.carts.add(cart); }
}
