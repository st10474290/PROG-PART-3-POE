package qana;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    public void generateMessageID() {

        Random random = new Random();

        messageID =
                String.valueOf(
                        1000000000L
                        + (long)
                        (random.nextDouble()
                                * 8999999999L));
    }

    public String checkRecipientCell(
            String recipient) {

        if (recipient.matches("^\\+27\\d{9}$")) {

            return "Cell phone number successfully captured.";

        } else {

            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String checkMessageLength(
            String message) {

        if (message.length() <= 250) {

            return "Message ready to send.";

        } else {

            int excess =
                    message.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess
                    + "; please reduce the size.";
        }
    }

    public String createMessageHash() {

        String[] words =
                message.split(" ");

        String firstWord =
                words[0].toUpperCase();

        String lastWord =
                words[words.length - 1]
                        .toUpperCase();

        return messageID.substring(0, 2)
                + ":"
                + messageNumber
                + ":"
                + firstWord
                + lastWord;
    }

   public String sentMessage(int option) {

    switch (option) {

        case 1:
            return "Message successfully sent.";

        case 2:
            return "Message disregarded.";

        case 3:

            storeMessage();

            return "Message successfully stored.";

        default:
            return "Invalid option.";
    }
}
public void storeMessage() {

    try {

        FileWriter file =
                new FileWriter(
                        "storedMessages.json",
                        true);

        String jsonMessage =
                "{"
                + "\"MessageID\":\"" + messageID + "\","
                + "\"Recipient\":\"" + recipient + "\","
                + "\"Message\":\"" + message + "\","
                + "\"MessageHash\":\"" + messageHash + "\""
                + "}";

        file.write(jsonMessage);

        file.write(System.lineSeparator());

        file.close();

    } catch (IOException e) {

        System.out.println(
                "Error storing message.");
    }
}
    public void setMessageData(
            int number,
            String recipient,
            String message) {

        this.messageNumber = number;
        this.recipient = recipient;
        this.message = message;

        generateMessageID();

        this.messageHash =
                createMessageHash();
    }

    public String printMessages() {

        return "Message ID: "
                + messageID
                + "\nMessage Hash: "
                + messageHash
                + "\nRecipient: "
                + recipient
                + "\nMessage: "
                + message;
    }

    public String getMessageID() {

        return messageID;
    }

    public String getMessageHash() {

        return messageHash;
    }

    public String getRecipient() {

        return recipient;
    }

    public String getMessage() {

        return message;
    }
}