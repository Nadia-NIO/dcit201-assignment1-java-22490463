//Name: Ibrahim Nadia Olabimpe
//Student ID: 22490463
//Question: 4 - Abstraction


public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null &&
                getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for " + dateTime);
    }
}
