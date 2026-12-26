// Name: Augustina Wokpeh | Student ID: 22459212 | Question: 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your registration is complete. Welcome to the new academic year."));
        service.add(new EmailNotification("student@ug.edu.gh",
                "Your course registration confirmation is available."));
        service.add(new PushNotification("tok_1234567890ABC",
                "You have a new notice from the faculty."));
        service.add(new SmsNotification("12345", "This SMS has an invalid phone number."));

        String longMessage = "This is a longer SMS message used to demonstrate that "
                + "the cost increases when the message exceeds one hundred and sixty characters. "
                + "The additional characters require a second SMS unit.";
        service.add(new SmsNotification("0559876543", longMessage));

        System.out.println("SENDING NOTIFICATIONS");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nSCHEDULING VALID SCHEDULABLE NOTIFICATIONS");
        service.scheduleAll("2027-01-05 09:00");
    }
}
