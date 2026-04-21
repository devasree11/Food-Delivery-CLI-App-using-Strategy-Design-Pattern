import java.util.Scanner;

// Strategy Interface
interface PaymentStrategy {
    void pay(int amount);
}

// Concrete Strategy 1
class CashPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Cash.");
    }
}

// Concrete Strategy 2
class UPIPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

// Concrete Strategy 3
class CardPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Card.");
    }
}

// Context Class
class Order {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void placeOrder(int amount) {
        if (paymentStrategy == null) {
            System.out.println("Select a payment method!");
            return;
        }
        paymentStrategy.pay(amount);
        System.out.println("Order placed successfully!");
    }
}

// Main CLI App
public class FoodDeliveryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Order order = new Order();

        System.out.println("Food Order Amount: 500");

        System.out.println("Choose Payment Method:");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Card");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                order.setPaymentStrategy(new CashPayment());
                break;
            case 2:
                order.setPaymentStrategy(new UPIPayment());
                break;
            case 3:
                order.setPaymentStrategy(new CardPayment());
                break;
            default:
                System.out.println("Invalid choice!");
        }

        order.placeOrder(500);

        sc.close();
    }
}