import java.util.ArrayList;
import java.util.List;

public class OnlineStore {
    private static List<User> users = new ArrayList<>();

    static{
        System.out.println("Start initialization!");

        Product item1 = new Product("Phone", "Apple", 1000, 1, "Iphone 14 Pro", "Electronics");
        Product item2 = new Product("Laptop", "Asus Tuf Gaming", 1000, 2, "Gaming laptop", "Electronics");

        Cart cart = new Cart();
        cart.addProduct(item1);
        cart.addProduct(item2);

        User user1 = new User("Maria", "maria@gmail.com", "12345");

        user1.addCart(cart);
        users.add(user1);
    }

    public static int QuantityInCart() {
        int quantity = 0;

        for (User user : users) {
            List<Cart> carts = user.getCarts();
            if (carts != null) {
                for (Cart cart : carts) {
                    List<Product> products = cart.getProducts();
                    if (products != null) {
                        for (Product product : products) {
                            quantity += product.getQuantity();
                        }
                    }
                }
            }
        }
        return quantity;
    }

    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { OnlineStore.users = users; }


}
