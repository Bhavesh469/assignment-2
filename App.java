import java.time.LocalDate;
public class App {
    public static void main(String[] args) {
        SettingsManager settings = new SettingsManager();
        settings.loadSettings();
        LogService logs = new LogService();
        OrderService orders = new OrderService(logs);
        OrderRequest req = new OrderRequest(
                "Ali", 101, 2, 999.99,
                "Karachi", true,
                "Handle carefully",
                LocalDate.of(2025, 11, 12)
        );
        PaymentHandler payment = new CashPayment();
        orders.processOrder(req, settings.getUserType(), payment);
        logs.exportLogs();
    }
}