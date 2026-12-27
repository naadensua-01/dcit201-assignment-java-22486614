// Name: Naa Densua Otoo Nartey
// Student ID: 22486614
// Question: 4

public class NotificationTest {
  public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // "Please read this. " is 18 characters, so 10 copies make 180
        String longMessage = "Please read this. ".repeat(10);

        service.add(new SmsNotification("0244123567", "Exams start on Monday."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This number is wrong."));
        service.add(new EmailNotification("ama@gmail.com",
                "Your course registration has been approved."));
        service.add(new EmailNotification("kofi.gmail.com", "This address has no @ sign."));
        service.add(new PushNotification("tok_abc12345", "Lecture moved to Room 4."));
        service.add(new PushNotification("tok_1", "This token is too short."));

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling ---");
        service.scheduleAll("2027-01-11 08:00");
    }
}
