import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MessageStoreTest {

    private MessageStore load() {
        MessageStore store = new MessageStore(5);
        store.addMessage(new Message("M001", "Jaide", "Connor", "Hey Connor, how’s your day?"));
        store.addMessage(new Message("M002", "Connor", "Brina", "Hi Brina, did you finish the project?"));
        store.addMessage(new Message("M003", "Brina", "Jaide", "Yes, I did! Sending it soon."));
        store.addMessage(new Message("M004", "Jaide", "Brina", "Great! Let me know if you need help."));
        store.addMessage(new Message("M005", "Connor", "Jaide", "Thanks for helping earlier today."));
        return store;
    }

    @Test
    public void testLongestMessage() {
        MessageStore s = load();
        assertEquals("Thanks for helping earlier today.", s.longestMessage());
    }

    @Test
    public void testSearchByMessageID() {
        MessageStore s = load();
        assertEquals("Connor : Hey Connor, how’s your day?", s.searchByMessageID("M001"));
    }
}
