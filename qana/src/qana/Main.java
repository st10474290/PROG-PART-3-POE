package qana;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Login login = new Login();
        MessageManager manager =
                new MessageManager();
manager.loadStoredMessages();
        // REGISTER
        System.out.println("===== REGISTER =====");

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Cell Number (+27...): ");
        String phone = scanner.nextLine();

        String registerMessage =
                login.registerUser(
                        username,
                        password,
                        phone);

        System.out.println(registerMessage);

        if (registerMessage.contains("successfully")) {

            login.setUserDetails(
                    firstName,
                    lastName,
                    username,
                    password);

            // LOGIN
            System.out.println("\n===== LOGIN =====");

            System.out.print("Username: ");
            String loginUser =
                    scanner.nextLine();

            System.out.print("Password: ");
            String loginPass =
                    scanner.nextLine();

            boolean loginStatus =
                    login.loginUser(
                            loginUser,
                            loginPass);

            System.out.println(
                    login.returnLoginStatus(
                            loginStatus));

            if (loginStatus) {

                System.out.println(
                        "\nWelcome to QuickChat.");

                System.out.print(
                        "How many messages would you like to send? ");

                int totalMessages =
                        Integer.parseInt(
                                scanner.nextLine());

                int option = 0;
                int sentMessages = 0;

                while (option != 3) {

                    System.out.println(
                            "\n===== MENU =====");

                    System.out.println(
                            "1. Send Messages");

                    System.out.println(
                            "2. Show Sent Messages Report");

                    System.out.println(
                            "3. Quit");

                    System.out.println(
                            "4. Stored Messages");

                    System.out.print(
                            "Choose Option: ");

                    option =
                            Integer.parseInt(
                                    scanner.nextLine());

                    switch (option) {

                        case 1:

                            for (int i = 1;
                                 i <= totalMessages;
                                 i++) {

                                Message msg =
                                        new Message();

                                System.out.println(
                                        "\nMessage " + i);

                                System.out.print(
                                        "Recipient Number: ");

                                String recipient =
                                        scanner.nextLine();

                                System.out.println(
                                        msg.checkRecipientCell(
                                                recipient));

                                System.out.print(
                                        "Enter Message: ");

                                String text =
                                        scanner.nextLine();

                                System.out.println(
                                        msg.checkMessageLength(
                                                text));

                                msg.setMessageData(
                                        i,
                                        recipient,
                                        text);

                                System.out.println(
                                        "\n1. Send");

                                System.out.println(
                                        "2. Disregard");

                                System.out.println(
                                        "3. Store");

                                int sendOption =
                                        Integer.parseInt(
                                                scanner.nextLine());

                                System.out.println(
                                        msg.sentMessage(
                                                sendOption));

                                if (sendOption == 1) {

                                    sentMessages++;

                                    manager.addSentMessage(
                                            msg.getMessage(),
                                            msg.getMessageHash(),
                                            msg.getMessageID(),
                                            msg.getRecipient());

                                    System.out.println(
                                            msg.printMessages());
                                }

                                else if (sendOption == 2) {

                                    manager.addDisregardedMessage(
                                            msg.getMessage());
                                }

                               else if (sendOption == 3) {

    msg.storeMessage();

    manager.addStoredMessage(
            msg.getMessage(),
            msg.getMessageHash(),
            msg.getMessageID(),
            msg.getRecipient());

    System.out.println(
            "Message successfully stored.");
}
                            }

                            break;

                        case 2:

                            System.out.println(
                                    manager.displayReport());

                            break;

                        case 4:

                            int storedOption;

                            do {

                                System.out.println(
                                        "\n===== STORED MESSAGES =====");

                                System.out.println(
                                        "1. Display Stored Messages");

                                System.out.println(
                                        "2. Longest Stored Message");

                                System.out.println(
                                        "3. Search By Recipient");

                                System.out.println(
                                        "4. Search By Message ID");

                                System.out.println(
                                        "5. Delete By Message Hash");

                                System.out.println(
                                        "6. Full Report");

                                System.out.println(
                                        "7. Back");

                                storedOption =
                                        Integer.parseInt(
                                                scanner.nextLine());

                                switch (storedOption) {

                                    case 1:

                                        System.out.println(
                                                manager.displayStoredMessages());
                                        break;

                                    case 2:

                                        System.out.println(
                                                manager.getLongestStoredMessage());
                                        break;

                                    case 3:

                                        System.out.print(
                                                "Recipient: ");

                                        String recipient =
                                                scanner.nextLine();

                                        System.out.println(
                                                manager.searchStoredRecipient(
                                                        recipient));
                                        break;

                                    case 4:

                                        System.out.print(
                                                "Message ID: ");

                                        String id =
                                                scanner.nextLine();

                                        System.out.println(
                                                manager.searchMessageID(
                                                        id));
                                        break;

                                    case 5:

                                        System.out.print(
                                                "Message Hash: ");

                                        String hash =
                                                scanner.nextLine();

                                        System.out.println(
                                                manager.deleteMessage(
                                                        hash));
                                        break;

                                    case 6:

                                        System.out.println(
                                                manager.displayReport());
                                        break;
                                }

                            } while (storedOption != 7);

                            break;

                        case 3:

                            System.out.println(
                                    "Goodbye.");
                            break;

                        default:

                            System.out.println(
                                    "Invalid option.");
                    }
                }

                System.out.println(
                        "\nTotal Messages Sent: "
                                + sentMessages);
            }
        }

        scanner.close();
    }
}