import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {

    // SURRENDER
    private Map<Integer, Integer> stock;

    public Inventory(Map<Integer, Integer> initialStock) {
        stock = new HashMap<>(initialStock);
    }

    public boolean processOrder(List<OrderLine> items) {

        if (items == null || items.isEmpty())
            return false;

        for (OrderLine item : items) {
            if (item == null || item.getQuantity() <= 0)
                return false;

            int productId = item.getProductId();
            int quantity = item.getQuantity();

            if (quantity <= 0 || !stock.containsKey(productId))
                return false;

            int totalQuantity = 0;

            for (OrderLine other : items) {
                if (other.getProductId() == productId)
                    totalQuantity += other.getQuantity();
            }

            if (totalQuantity > stock.get(productId))
                return false;
        }

        for (OrderLine item : items) {

            int productId = item.getProductId();
            int quantity = item.getQuantity();

            stock.put(productId, stock.get(productId) - quantity);
        }

        return true;
    }

    public int getStock(int productId) {

        return stock.getOrDefault(productId, 0);
    }
}
