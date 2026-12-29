import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practise {

    public void Main(String[] args) {

        // Input list of orders with items
        List<Order> orders = Arrays.asList(
                new Order(1, Arrays.asList(
                        new Item("Laptop", "Electronics", 1200.00),
                        new Item("Mouse", "Accessories", 25.00),
                        new Item("Keyboard", "Accessories", 45.00)
                )),
                new Order(2, Arrays.asList(
                        new Item("Monitor", "Electronics", 300.00),
                        new Item("Headphones", "Accessories", 80.00),
                        new Item("Webcam", "Electronics", 60.00)
                )),
                new Order(3, Arrays.asList(
                        new Item("Mobile Phone", "Electronics", 900.00),
                        new Item("Smart Watch", "Electronics", 250.00),
                        new Item("Bluetooth Speaker", "Electronics", 150.00)
                )),
                new Order(4, Arrays.asList(
                        new Item("Tablet", "Electronics", 600.00),
                        new Item("Power Bank", "Accessories", 40.00),
                        new Item("USB Cable", "Accessories", 15.00)
                ))
        );

        // 1. Calculate total price of all items
        double totalPrice = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(Item::getPrice)
                .sum();

        System.out.println("Total price of all orders: " + totalPrice);

        // 2. Group items by category and calculate category-wise total
        Map<String, Double> catTotals = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getCategory,
                        Collectors.summingDouble(Item::getPrice)
                ));

        System.out.println("\nCategory-wise total:");

        catTotals.forEach((category, price) ->
                System.out.println(category + " : " + price)
        );


        // 3. Find the most expensive item using max()
        Item maxPriceItem = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .max(Comparator.comparingDouble(Item::getPrice))
                .orElse(null);

        System.out.println("\nMost expensive item:");
        System.out.println(maxPriceItem);


        // 4. Find the cheapest item using min()
        Item minPriceItem = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .min(Comparator.comparingDouble(Item::getPrice))
                .orElse(null);

        System.out.println("\nCheapest item:");
        System.out.println(minPriceItem);
    }

    // Order class
    static class Order {

        private int orderId;
        private List<Item> items;

        public Order(int orderId, List<Item> items) {
            this.orderId = orderId;
            this.items = items;
        }

        public int getOrderId() {
            return orderId;
        }

        public List<Item> getItems() {
            return items;
        }
    }

    // Item class
    static class Item {

        private String name;
        private String category;
        private double price;

        public Item(String name, String category, double price) {
            this.name = name;
            this.category = category;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "Item{" +
                    "name='" + name + '\'' +
                    ", category='" + category + '\'' +
                    ", price=" + price +
                    '}';
        }
    }

}
