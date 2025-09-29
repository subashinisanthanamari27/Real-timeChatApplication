package behavioral.observer;

import java.util.logging.Logger;

public class EmailNotifier implements StockObserver {
    private static final Logger logger = Logger.getLogger(EmailNotifier.class.getName());
    private String email;

    public EmailNotifier(String email) {
        this.email = email;
    }

    @Override
    public void update(String stockSymbol, double price) {
        logger.info("Email sent to " + email +
                ": Stock " + stockSymbol + " price updated to ₹" + price);
    }
}