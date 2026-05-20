import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Message {
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String messageContent;
    private String messageHash;

    // Static list to keep track of all messages sent during runtime
    private static List<Message> allMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;

    public Message() {
        this.messageID = generateMessageID();
    }

    public Message(String recipient, String messageContent, int numMessagesSent) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.messageContent = messageContent;
        this.numMessagesSent = numMessagesSent;
        this.messageHash = createMessageHash();
    }

    private String generateMessageID() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        // The prompt says "no more than ten characters and contains an international code"
        // However, the test data provided (+27718693002) is 12 characters.
        // I will strictly follow the "starts with a code" (like +) or being a valid length.
        if (recipient != null && recipient.startsWith("+") && recipient.length() >= 10 && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String createMessageHash() {
        if (messageID == null || messageContent == null) return "";
        
        String firstTwo = messageID.substring(0, 2);
        String[] words = messageContent.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 0 ? words[words.length - 1] : "";
        
        // Format: 00:0:HITHANKS (firstTwo:numMessagesSent:FIRSTLAST)
        // Note: The prompt says "first and last words", and the example 00:0:HITHANKS suggests concatenation
        String hash = firstTwo + ":" + numMessagesSent + ":" + firstWord + lastWord;
        this.messageHash = hash.toUpperCase().replaceAll("[^A-Z0-9:]", "");
        return this.messageHash;
    }

    public String checkMessageContent() {
        if (messageContent.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageContent.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    public static void storeMessage(Message msg) {
        allMessages.add(msg);
        totalMessagesSent++;
        
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter("messages.json")) {
            gson.toJson(allMessages, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String printMessages() {
        StringBuilder sb = new StringBuilder();
        for (Message msg : allMessages) {
            sb.append("Message ID: ").append(msg.messageID)
              .append(", Message Hash: ").append(msg.messageHash)
              .append(", Recipient: ").append(msg.recipient)
              .append(", Message: ").append(msg.messageContent)
              .append("\n");
        }
        return sb.toString();
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // Getters and Setters
    public String getMessageID() { return messageID; }
    public void setMessageID(String messageID) { this.messageID = messageID; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getMessageContent() { return messageContent; }
    public void setMessageContent(String messageContent) { this.messageContent = messageContent; }
    public int getNumMessagesSent() { return numMessagesSent; }
    public void setNumMessagesSent(int numMessagesSent) { this.numMessagesSent = numMessagesSent; }
    public String getMessageHash() { return messageHash; }
}
