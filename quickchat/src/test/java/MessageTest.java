import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testCheckMessageContentSuccess() {
        Message msg = new Message();
        msg.setMessageContent("This is a short message.");
        assertEquals("Message ready to send.", msg.checkMessageContent());
    }

    @Test
    public void testCheckMessageContentFailure() {
        Message msg = new Message();
        StringBuilder longMsg = new StringBuilder();
        for (int i = 0; i < 251; i++) {
            longMsg.append("a");
        }
        msg.setMessageContent(longMsg.toString());
        assertEquals("Message exceeds 250 characters by 1; please reduce the size.", msg.checkMessageContent());
    }

    @Test
    public void testCheckRecipientCellSuccess() {
        Message msg = new Message();
        msg.setRecipient("+27718693002");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testCheckRecipientCellFailure() {
        Message msg = new Message();
        msg.setRecipient("08575975889"); // No international code (+)
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell());
    }

    @Test
    public void testCreateMessageHash() {
        // Test Case 1 data:
        // MessageID: Auto generated (we'll mock it for the test)
        // Num sent messages: 0
        // Message: "Hi Mike, can you join us for dinner tonight?"
        // Expected Hash: 00:0:HINIGHT (if ID starts with 00)
        
        Message msg = new Message();
        msg.setMessageID("0012345678");
        msg.setNumMessagesSent(0);
        msg.setMessageContent("Hi Mike, can you join us for dinner tonight?");
        
        // The prompt says: 00:0:HITONIGHT
        // My implementation: firstTwo + ":" + num + ":" + firstWord + lastWord
        // firstWord: Hi, lastWord: tonight? -> HITONIGHT? -> HITONIGHT (after regex)
        assertEquals("00:0:HITONIGHT", msg.createMessageHash());
    }

    @Test
    public void testMessageIDCreation() {
        Message msg = new Message();
        assertNotNull(msg.getMessageID());
        assertEquals(10, msg.getMessageID().length());
        assertTrue(msg.checkMessageID());
    }
}
