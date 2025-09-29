package behavioral.strategy;

import java.util.logging.Logger;

public class PaymentProcessor {
    private static final Logger logger = Logger.getLogger(PaymentProcessor.class.getName());
    private PaymentStrategy strategy;

    // Set the strategy dynamically
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    // Perform payment using the chosen strategy
    public void processPayment(double amount) {
        try {
            if (strategy == null) {
                throw new IllegalStateException("No payment method selected");
            }
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero");
            }
            strategy.pay(amount);
        } catch (Exception e) {
            logger.severe("Payment failed: " + e.getMessage());
        }
    }
}