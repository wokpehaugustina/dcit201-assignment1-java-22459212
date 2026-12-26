// Name: Augustina Wokpeh | Student ID: 22459212 | Question: 4
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: Invalid recipient for " + getChannel() + " notification (" + recipient + ").";
        }

        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("Channel: %s | Recipient: %s | Message: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
