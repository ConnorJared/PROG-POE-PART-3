import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;

public class Message {

    private String id;
    private String sender;
    private String recipient;
    private String message;
    private String hash;

    public Message(String id, String sender, String recipient, String message) {
        this.id = id;
        this.sender = sender;
        this.recipient = recipient;
        this.message = message;
        this.hash = generateHash(id + sender + recipient + message);
    }

    private String generateHash(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(text.getBytes());
            Formatter formatter = new Formatter();
            for (byte b : bytes) {
                formatter.format("%02x", b);
            }
            String h = formatter.toString();
            formatter.close();
            return h;
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }

    public String getId() { return id; }
    public String getSender() { return sender; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public String getHash() { return hash; }
}
