//Name: Ibrahim Nadia Olabimpe
//Student ID: 22490463
//Question: 4 - Abstraction


public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your package has been dispatched and will arrive soon."));

        service.add(new EmailNotification(
                "student@example.com",
                "Your registration was successful."));

        service.add(new PushNotification(
                "tok_123456789",
                "You have a new notification."));

        service.add(new SmsNotification(
                "12345",
                "This notification has an invalid phone number."));

        service.add(new SmsNotification(
                "0201234567",
                "This is a longer SMS message designed to exceed 160 characters. " +
                        "It demonstrates how the system calculates the cost of multiple " +
                        "SMS segments when the message length exceeds the normal limit."));

        double total = service.sendAll();

        System.out.printf("Total notification cost: GHS %.2f%n", total);

        System.out.println("\nScheduling notifications:");
        service.scheduleAll("2027-01-05 10:00");
    }
}
