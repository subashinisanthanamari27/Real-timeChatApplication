package behavioral.strategy;

import java.util.logging.Logger;

public class BitcoinPayment implements PaymentStrategy {
    private static final Logger logger = Logger.getLogger(BitcoinPayment.class.getName());
    private String walletAddress;

    public BitcoinPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) throws Exception {
        if (walletAddress == null || walletAddress.isBlank()) {
            throw new IllegalArgumentException("Invalid Bitcoin wallet address");
        }
        logger.info("Paid ₹" + amount + " using Bitcoin wallet " + walletAddress);
    }
}