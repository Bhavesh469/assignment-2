import java.io.File;
import java.util.Scanner;
public class SettingsManager {
    private UserType userType = UserType.REGULAR;
    private PaymentType paymentType = PaymentType.CASH;
    public void loadSettings() {
        try {
            File f = new File("settings.conf");
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.startsWith("U")) userType = UserType.valueOf(line.substring(2));
                if (line.startsWith("P")) paymentType = PaymentType.valueOf(line.substring(2));
            }
        } catch (Exception ex) {
            System.out.println("Settings not loaded, using defaults");
        }
    }
    public UserType getUserType() { return userType; }
    public PaymentType getPaymentType() { return paymentType; }
}