package qana;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class MessageManager {

    // Sent Messages
    private String[] sentMessages = new String[100];
    private String[] sentRecipients = new String[100];
    private String[] sentHashes = new String[100];
    private String[] sentIDs = new String[100];

    // Stored Messages
    private String[] storedMessages = new String[100];
    private String[] storedRecipients = new String[100];
    private String[] storedHashes = new String[100];
    private String[] storedIDs = new String[100];

    // Disregarded Messages
    private String[] disregardedMessages = new String[100];

    private int sentCount = 0;
    private int storedCount = 0;
    private int disregardedCount = 0;
public void loadStoredMessages() {

    try {

        BufferedReader reader =
                new BufferedReader(
                        new FileReader(
                                "storedMessages.json"));

        String line;

        while ((line = reader.readLine())
                != null) {

            String id =
                    extractValue(
                            line,
                            "MessageID");

            String recipient =
                    extractValue(
                            line,
                            "Recipient");

            String message =
                    extractValue(
                            line,
                            "Message");

            String hash =
                    extractValue(
                            line,
                            "MessageHash");

            addStoredMessage(
                    message,
                    hash,
                    id,
                    recipient);
        }

        reader.close();

    } catch (IOException e) {

        System.out.println(
                "No stored messages found.");
    }
}
private String extractValue(
        String json,
        String key) {

    String search =
            "\"" + key + "\":\"";

    int start =
            json.indexOf(search)
                    + search.length();

    int end =
            json.indexOf("\"",
                    start);

    return json.substring(
            start,
            end);
}
    // Add Sent Message
    public void addSentMessage(String message,
                               String hash,
                               String id,
                               String recipient) {

        sentMessages[sentCount] = message;
        sentRecipients[sentCount] = recipient;
        sentHashes[sentCount] = hash;
        sentIDs[sentCount] = id;

        sentCount++;
    }

    // Add Stored Message
    public void addStoredMessage(String message,
                                 String hash,
                                 String id,
                                 String recipient) {

        storedMessages[storedCount] = message;
        storedRecipients[storedCount] = recipient;
        storedHashes[storedCount] = hash;
        storedIDs[storedCount] = id;

        storedCount++;
    }

    // Add Disregarded Message
    public void addDisregardedMessage(String message) {

        disregardedMessages[disregardedCount] = message;
        disregardedCount++;
    }

    // Display Stored Messages
    public String displayStoredMessages() {

        String output = "";

        for (int i = 0; i < storedCount; i++) {

            output += "\nRecipient: "
                    + storedRecipients[i]
                    + "\nMessage: "
                    + storedMessages[i]
                    + "\n";
        }

        return output;
    }

    // Longest Stored Message
    public String getLongestStoredMessage() {

        if (storedCount == 0) {

            return "No stored messages.";
        }

        String longest = storedMessages[0];

        for (int i = 1; i < storedCount; i++) {

            if (storedMessages[i].length()
                    > longest.length()) {

                longest = storedMessages[i];
            }
        }

        return longest;
    }

    // Search Stored Messages By Recipient
    public String searchStoredRecipient(
            String recipient) {

        String result = "";

        for (int i = 0; i < storedCount; i++) {

            if (storedRecipients[i].equals(recipient)) {

                result += storedMessages[i] + "\n";
            }
        }

        if (result.equals("")) {

            return "No messages found.";
        }

        return result;
    }

    // Search Message ID
    public String searchMessageID(String id) {

        for (int i = 0; i < storedCount; i++) {

            if (storedIDs[i].equals(id)) {

                return "Recipient: "
                        + storedRecipients[i]
                        + "\nMessage: "
                        + storedMessages[i];
            }
        }

        return "Message not found.";
    }

    // Delete By Message Hash
    public String deleteMessage(String hash) {

        for (int i = 0; i < storedCount; i++) {

            if (storedHashes[i].equals(hash)) {

                String deletedMessage =
                        storedMessages[i];

                storedMessages[i] = "";
                storedRecipients[i] = "";
                storedHashes[i] = "";
                storedIDs[i] = "";

                return "Message: "
                        + deletedMessage
                        + " successfully deleted.";
            }
        }

        return "Message not found.";
    }

    // Full Report
    public String displayReport() {

        String report = "";

        for (int i = 0; i < storedCount; i++) {

            if (!storedMessages[i].equals("")) {

                report += "\n---------------------";
                report += "\nMessage Hash: "
                        + storedHashes[i];
                report += "\nRecipient: "
                        + storedRecipients[i];
                report += "\nMessage: "
                        + storedMessages[i];
                report += "\n---------------------\n";
            }
        }

        return report;
    }
}