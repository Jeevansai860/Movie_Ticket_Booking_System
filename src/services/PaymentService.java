package services;

public class PaymentService {
    public boolean processPayment(String userId, double amount) {
        System.out.println("Processing payment of $" + amount + " for user " + userId + "...");
        return true;
    }

    public void refund(String userId, double amount) {
        System.out.println("Refunding $" + amount + " to user " + userId + ".");
    }
}