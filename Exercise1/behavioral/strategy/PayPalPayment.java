package behavioral.strategy;

import java.util.logging.Logger;

public class PayPalPayment implements PaymentStrategy {
    private static final Logger logger = Logger.getLogger(PayPalPayment.class.getName());
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) throws Exception {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid PayPal email");
        }
        logger.info("Paid ₹" + amount + " using PayPal account: " + email);
    }
}