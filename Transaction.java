import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final String type;
    private final double amount;
    private final LocalDateTime dateTime;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public Transaction(String type, double amount) {

        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    // Display Transaction Details
    public void displayTransaction() {

        System.out.printf(
                "%-12s | Rs. %10.2f | %s%n",
                type,
                amount,
                dateTime.format(FORMATTER)
        );
    }
}