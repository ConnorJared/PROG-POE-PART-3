public class MessageStore {

    private String[] ids;
    private String[] senders;
    private String[] recipients;
    private String[] messages;
    private String[] hashes;

    private int count = 0;

    public MessageStore(int size) {
        ids = new String[size];
        senders = new String[size];
        recipients = new String[size];
        messages = new String[size];
        hashes = new String[size];
    }

    public void addMessage(Message m) {
        ids[count] = m.getId();
        senders[count] = m.getSender();
        recipients[count] = m.getRecipient();
        messages[count] = m.getMessage();
        hashes[count] = m.getHash();
        count++;
    }

    public String displaySendersAndRecipients() {
        String result = "";
        for (int i = 0; i < count; i++) {
            result += senders[i] + " → " + recipients[i] + "\n";
        }
        return result;
    }

    public String longestMessage() {
        String longest = messages[0];
        for (int i = 1; i < count; i++) {
            if (messages[i].length() > longest.length()) {
                longest = messages[i];
            }
        }
        return longest;
    }

    public String searchByMessageID(String id) {
        for (int i = 0; i < count; i++) {
            if (ids[i].equals(id)) {
                return recipients[i] + " : " + messages[i];
            }
        }
        return "Message ID not found.";
    }

    public String searchMessagesByRecipient(String r) {
        String result = "";
        for (int i = 0; i < count; i++) {
            if (recipients[i].equalsIgnoreCase(r)) {
                result += messages[i] + "\n";
            }
        }
        return result.isEmpty() ? "No messages found." : result;
    }

    public boolean deleteMessageByHash(String hash) {
        for (int i = 0; i < count; i++) {

            if (hashes[i].equals(hash)) {

                for (int j = i; j < count - 1; j++) {
                    ids[j] = ids[j + 1];
                    senders[j] = senders[j + 1];
                    recipients[j] = recipients[j + 1];
                    messages[j] = messages[j + 1];
                    hashes[j] = hashes[j + 1];
                }

                count--;
                return true;
            }
        }
        return false;
    }

    public String generateReport() {
        String report = "";
        for (int i = 0; i < count; i++) {
            report += "ID: " + ids[i] + "\n";
            report += "Hash: " + hashes[i] + "\n";
            report += "Sender: " + senders[i] + "\n";
            report += "Recipient: " + recipients[i] + "\n";
            report += "Message: " + messages[i] + "\n\n";
        }
        return report;
    }

    public int getCount() { return count; }
    public String[] getIDs() { return ids; }
    public String[] getHashes() { return hashes; }
}
