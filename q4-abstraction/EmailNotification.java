//Name: Ibrahim Nadia Olabimpe
//Student ID: 22490463
//Question: 4 - Abstraction




public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int at = getRecipient().indexOf('@');

        return at > 0 && getRecipient().indexOf('.', at) > at + 1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("Email scheduled for " + dateTime);
    }
}
