import java.util.ArrayList;
import java.util.List;

public class OnlineStore {
    private static List<User> users = new ArrayList<>();

    public static void purchaseAll(List<Purchasable> items) {
        if (items == null) return;
        for (Purchasable item : items) {
            if (item != null) item.purchase();
        }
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

    public static List<User> getUsers() { return users; }
    public static void setUsers(List<User> users) { OnlineStore.users = users; }

}
