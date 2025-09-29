package behavioral.observer;

import java.util.logging.Logger;

public class MobileNotifier implements StockObserver {
    private static final Logger logger = Logger.getLogger(MobileNotifier.class.getName());
    private String phoneNumber;

    public MobileNotifier(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String stockSymbol, double price) {
        logger.info("Mobile Notification to " + phoneNumber +
                ": Stock " + stockSymbol + " price updated to ₹" + price);
    }
}