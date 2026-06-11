package qana;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageManagerTest {

    @Test
    public void testAddStoredMessage() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                "Did you get the cake?",
                "12:1:DIDCAKE",
                "1234567890",
                "+27834557896");

        String result =
                manager.displayStoredMessages();

        assertTrue(
                result.contains(
                        "Did you get the cake?"));
    }

    @Test
    public void testLongestStoredMessage() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                "Hi",
                "11:1:HIHI",
                "1111111111",
                "+27830000001");

        manager.addStoredMessage(
                "Where are you? You are late! I have asked you to be on time.",
                "22:2:WHERETIME",
                "2222222222",
                "+27830000002");

        assertEquals(
                "Where are you? You are late! I have asked you to be on time.",
                manager.getLongestStoredMessage());
    }

    @Test
    public void testSearchStoredRecipient() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                "Hello John",
                "33:1:HELLOJOHN",
                "3333333333",
                "+27838884567");

        String result =
                manager.searchStoredRecipient(
                        "+27838884567");

        assertTrue(
                result.contains(
                        "Hello John"));
    }

    @Test
    public void testSearchMessageID() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                "Test Message",
                "44:1:TESTMESSAGE",
                "4444444444",
                "+27830000003");

        String result =
                manager.searchMessageID(
                        "4444444444");

        assertTrue(
                result.contains(
                        "Test Message"));
    }

    @Test
    public void testDeleteMessage() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                "Delete Me",
                "55:1:DELETEME",
                "5555555555",
                "+27830000004");

        String result =
                manager.deleteMessage(
                        "55:1:DELETEME");

        assertEquals(
                "Message: Delete Me successfully deleted.",
                result);
    }

    @Test
    public void testDisplayReport() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                "Report Test",
                "66:1:REPORTTEST",
                "6666666666",
                "+27830000005");

        String report =
                manager.displayReport();

        assertTrue(
                report.contains(
                        "Report Test"));

        assertTrue(
                report.contains(
                        "+27830000005"));
    }

    @Test
    public void testNoStoredMessages() {

        MessageManager manager =
                new MessageManager();

        assertEquals(
                "No stored messages.",
                manager.getLongestStoredMessage());
    }

    @Test
    public void testRecipientNotFound() {

        MessageManager manager =
                new MessageManager();

        String result =
                manager.searchStoredRecipient(
                        "+27839999999");

        assertEquals(
                "No messages found.",
                result);
    }

    @Test
    public void testMessageIDNotFound() {

        MessageManager manager =
                new MessageManager();

        assertEquals(
                "Message not found.",
                manager.searchMessageID(
                        "9999999999"));
    }

    @Test
    public void testDeleteMessageNotFound() {

        MessageManager manager =
                new MessageManager();

        assertEquals(
                "Message not found.",
                manager.deleteMessage(
                        "INVALIDHASH"));
    }
}