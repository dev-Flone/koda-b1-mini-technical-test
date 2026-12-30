import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private Map<Integer, CartItem> items = new HashMap<>();

    public boolean addItem(Product product, int quantity) {

        if (quantity <= 0)
            return false;

        // SURRENDER
        int productId = product.getId();

        if (items.containsKey(productId)) {
            items.get(productId).addQuantity(quantity);
        } else {
            items.put(productId, new CartItem(product, quantity));
        }

        return true;

    }

    public boolean removeItem(int productId) {
        return items.remove(productId) != null;
    }

    public double getTotalPrice() {
        long total = 0;
        for (CartItem item : items.values()) {
            total += item.getSubtotal();
        }

        return total;
    }

    // SURRENDER

}
