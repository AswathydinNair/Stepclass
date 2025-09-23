import java.time.LocalDateTime; 
import java.util.*; 
 
final class Product { 
    private final String productId; 
    private final String name; 
    private final String category; 
    private final String manufacturer; 
    private final double basePrice; 
    private final double weight; 
    private final String[] features; 
    private final Map<String, String> specifications; 
 
    private Product(String productId, String name, String category, String 
manufacturer, double basePrice, double weight, String[] features, Map<String, 
String> specifications) { 
        this.productId = productId; 
        this.name = name; 
        this.category = category; 
        this.manufacturer = manufacturer; 
        this.basePrice = basePrice; 
        this.weight = weight; 
        this.features = Arrays.copyOf(features, features.length); 
        this.specifications = new HashMap<>(specifications); 
    } 
 
    public static Product createElectronics(String id, String name, String 
manufacturer, double price, double weight, String[] features, Map<String, String> 
specs) { 
        return new Product(id, name, "Electronics", manufacturer, price, weight, 
features, specs); 
    } 
 
    public static Product createClothing(String id, String name, String 
manufacturer, double price, double weight, String[] features, Map<String, String> 
specs) { 
        return new Product(id, name, "Clothing", manufacturer, price, weight, 
features, specs); 
    } 
 
    public static Product createBooks(String id, String name, String manufacturer, 
double price, double weight, String[] features, Map<String, String> specs) { 
        return new Product(id, name, "Books", manufacturer, price, weight, 
features, specs); 
    } 
 
    public String getProductId() { return productId; } 
    public String getName() { return name; } 
    public String getCategory() { return category; } 
    public String getManufacturer() { return manufacturer; } 
    public double getBasePrice() { return basePrice; } 
    public double getWeight() { return weight; } 
    public String[] getFeatures() { return Arrays.copyOf(features, 
features.length); } 
    public Map<String, String> getSpecifications() { return new 
HashMap<>(specifications); } 
 
    public final double calculateTax(String region) { 
        if (region.equalsIgnoreCase("US")) return basePrice * 0.07; 
        if (region.equalsIgnoreCase("EU")) return basePrice * 0.20; 
        return basePrice * 0.10; 
    } 
 
    public String toString() { return name + " (" + category + ")"; } 
} 
 
class Customer { 
    private final String customerId; 
    private final String email; 
    private String name; 
    private String phoneNumber; 
    private String preferredLanguage; 
    private final String accountCreationDate; 
 
    public Customer(String customerId, String email, String name) { 
        this.customerId = customerId; 
        this.email = email; 
        this.name = name; 
        this.accountCreationDate = LocalDateTime.now().toString(); 
    } 
 
    String getCreditRating() { return "Good"; } 
    public String getPublicProfile() { return "Customer: " + name; } 
    public String toString() { return "CustomerID=" + customerId + ", Email=" + 
email; } 
} 
 
class ShoppingCart { 
    private final String cartId; 
    private final String customerId; 
    private List<Object> items = new ArrayList<>(); 
    private double totalAmount; 
    private int itemCount; 
 
    public ShoppingCart(String cartId, String customerId) { 
        this.cartId = cartId; 
        this.customerId = customerId; 
    } 
 
    public boolean addItem(Object product, int quantity) { 
        if (product instanceof Product) { 
            items.add(product); 
            totalAmount += ((Product) product).getBasePrice() * quantity; 
            itemCount += quantity; 
            return true; 
        } 
        return false; 
    } 
 
    private double calculateDiscount() { 
        if (itemCount > 5) return totalAmount * 0.1; 
        return 0; 
    } 
 
    String getCartSummary() { 
        return "Items=" + itemCount + ", Total=" + (totalAmount - 
calculateDiscount()); 
    } 
 
    public String toString() { return "CartID=" + cartId + " for " + customerId; } 
} 
 
class Order { 
    private final String orderId; 
    private final LocalDateTime orderTime; 
    public Order(String orderId) { 
        this.orderId = orderId; 
        this.orderTime = LocalDateTime.now(); 
    } 
    public String toString() { return "Order " + orderId + " at " + orderTime; } 
} 
 
class PaymentProcessor { 
    private final String processorId; 
    private final String securityKey; 
    public PaymentProcessor(String processorId, String securityKey) { 
        this.processorId = processorId; 
        this.securityKey = securityKey; 
    } 
    public String toString() { return "Processor " + processorId; } 
} 
 
class ShippingCalculator { 
    private final Map<String, Double> shippingRates; 
    public ShippingCalculator(Map<String, Double> shippingRates) { 
        this.shippingRates = new HashMap<>(shippingRates); 
    } 
    public double calculate(String region) { 
        return shippingRates.getOrDefault(region, 10.0); 
    } 
} 
 
public final class ECommerceSystem { 
    private static final Map<String, Object> productCatalog = new HashMap<>(); 
 
    public static boolean processOrder(Object order, Object customer) { 
        if (order instanceof Order && customer instanceof Customer) return true; 
        return false; 
    } 
 
    public static void addProduct(Product product) { 
        productCatalog.put(product.getProductId(), product); 
    } 
 
public static void main(String[] args) { 
Product p1 = Product.createElectronics("E001", "Laptop", "Dell", 800.0, 
2.5, new String[]{"i7", "16GB RAM"}, Map.of("OS", "Windows")); 
addProduct(p1); 
Customer c1 = new Customer("C001", "alice@example.com", "Alice"); 
ShoppingCart cart = new ShoppingCart("Cart001", c1.toString()); 
cart.addItem(p1, 2); 
System.out.println(cart.getCartSummary()); 
Order o1 = new Order("O001"); 
System.out.println(processOrder(o1, c1)); 
} 
}
