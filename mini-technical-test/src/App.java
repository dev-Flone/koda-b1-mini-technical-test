import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {

        // ================== Question 1 ==================

        // Example 1
        BankAccount account = new BankAccount(100000);

        account.deposit(50000);
        account.withdraw(30000);
        System.out.println(account.getBalance());

        // Example 2
        BankAccount account2 = new BankAccount(100000);

        System.out.println(account2.withdraw(150000));
        System.out.println(account2.deposit(-50000));
        System.out.println(account2.getBalance());

        System.out.println("=============================================");

        // ================== Question 2 ==================

        List<Employee> employees = List.of(
                new PermanentEmployee("Andi", 5000000, 500000),
                new ContractedEmployee("Budi", 120, 25000));

        PayrollService service = new PayrollService();

        System.out.println(service.calculateTotalSalary(employees));

        System.out.println("=============================================");

        // SURRENDER

        // ================== Question 3 ==================

        Product keyboard = new Product(1, "Keyboard", 300000);
        Product mouse = new Product(2, "Mouse", 150000);
        ShoppingCart cart = new ShoppingCart();

        cart.addItem(keyboard, 2);
        cart.addItem(mouse, 1);
        cart.addItem(keyboard, 1);
        System.out.println(cart.getTotalPrice());

        cart.removeItem(1);
        System.out.println(cart.getTotalPrice());

        System.out.println("=============================================");

        // ================== Question 4 ==================

        Inventory inventory = new Inventory(Map.of(1, 10, 2, 5, 3, 8));
        List<OrderLine> items = List.of(
                new OrderLine(1, 3),
                new OrderLine(2, 2));

        System.out.println(inventory.processOrder(items));
        System.out.println(inventory.getStock(1));
        System.out.println(inventory.getStock(2));
        System.out.println(inventory.getStock(3));
    }
}
