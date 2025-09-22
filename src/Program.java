import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.*;
import java.util.List;

public class Program {
    public static void main(String[] args) {
        System.out.println("Всего товаров в корзинах: " + OnlineStore.QuantityInCart());


        DigitalProduct eBook = new DigitalProduct("eBook", "Apple", 1000, 1, "Ebook FR2000", "Electronics", 18294);
        PhysicalProduct laptop = new PhysicalProduct("Laptop", "Asus Tuf Gaming", 1000, 2, "Gaming laptop", "Electronics", 0.777);

        Cart cart = new Cart();
        cart.addProduct(eBook);
        cart.addProduct(laptop);

        User user1 = new User("Maria", "maria@gmail.com", "12345");

        user1.addCart(cart);
        OnlineStore.getUsers().add(user1);

        System.out.println("Всего товаров в корзинах: " + OnlineStore.QuantityInCart());

        Purchasable[] items = {eBook, laptop};
        OnlineStore.purchaseAll(List.of(items));
    }
}