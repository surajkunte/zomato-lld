import models.*;
import services.*;
import enums.OrderStatus;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Initialize services
        UserService userService = new UserService();
        RestaurantService restaurantService = new RestaurantService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();
        DriverService driverService = new DriverService();

        // Create admin and city
        Admin admin = new Admin("Admin1");
        Location bangaloreLoc = new Location(12.9716, 77.5946);
        City city1 = new City("Bangalore");
        admin.addCity(city1);

        // Create user
        Location userLoc = new Location(12.9716, 77.5946);
        Address userAddress = new Address("Bangalore", "Karnataka", "560001", userLoc);
        User user = new User("U1", "John Doe", "1234567890", userAddress);
        userService.addUser(user);

        // Create restaurant
        Location restLoc = new Location(12.9716, 77.5946);
        Address restAddress = new Address("Bangalore", "Karnataka", "560001", restLoc);
        Restaurant restaurant = new Restaurant("R1", "Pizza Hut", restAddress);
        Item pizza = new Item("I1", "Margherita Pizza", 250.0);
        restaurant.addItem(pizza);
        restaurantService.addRestaurant(restaurant);

        // Create driver
        Location driverLoc = new Location(12.9716, 77.5946);
        Driver driver = new Driver("D1", "Driver1", driverLoc);
        driverService.addDriver(driver);
        orderService.addDriver(driver);

        // User adds to cart
        user.addToCart(pizza, 2);

        // Place order
        Map<Item, Integer> orderItems = new HashMap<>();
        orderItems.put(pizza, 2);
        Order order = orderService.placeOrder(user, restaurant, orderItems);

        // Process payment
        Payment payment = new Payment("P1", order.getTotalAmount());
        boolean paymentSuccess = paymentService.processPayment(payment);

        if (paymentSuccess) {
            System.out.println("Order placed successfully! Order ID: " + order.getOrderId());
            System.out.println("Total Amount: " + order.getTotalAmount());
            System.out.println("Order Status: " + order.getOrderStatus());
        } else {
            System.out.println("Payment failed!");
        }
    }
}
