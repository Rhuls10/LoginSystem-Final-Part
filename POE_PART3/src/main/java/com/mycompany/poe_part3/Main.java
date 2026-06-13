 package com.mycompany.poe_part3;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Login login = new Login();
        MessageManager manager = new MessageManager();

        String firstName;
        String lastName;
        String username;
        String password;
        String phone;

        // ==========================
        // REGISTRATION
        // ==========================

        System.out.println("===== REGISTRATION =====");

        System.out.print("First Name: ");
        firstName = input.nextLine();

        System.out.print("Last Name: ");
        lastName = input.nextLine();

        boolean registered = false;

        while (!registered) {

            System.out.print("Username: ");
            username = input.nextLine();

            System.out.print("Password: ");
            password = input.nextLine();

            System.out.print("Cell Number (+27xxxxxxxxx): ");
            phone = input.nextLine();

            String result =
                    login.registerUser(username,
                            password,
                            phone);

            System.out.println(result);

            if (result.equals("User successfully registered.")) {
                registered = true;
            }
        }

        // ==========================
        // LOGIN
        // ==========================

        boolean loginSuccess = false;

        System.out.println("\n===== LOGIN =====");

        while (!loginSuccess) {

            System.out.print("Username: ");
            username = input.nextLine();

            System.out.print("Password: ");
            password = input.nextLine();

            loginSuccess =
                    login.loginUser(username,
                            password);

            System.out.println(
                    login.returnLoginStatus(
                            loginSuccess,
                            firstName,
                            lastName));
        }

        // ==========================
        // QUICKCHAT MENU
        // ==========================

        int choice;

        do {

            System.out.println("\n===== QUICKCHAT =====");
            System.out.println("1. Send Messages");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Stored Messages");
            System.out.println("4. Quit");

            System.out.print("Choose option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.print(
                            "How many messages would you like to send? ");

                    int numberOfMessages = input.nextInt();
                    input.nextLine();

                    for (int i = 0; i < numberOfMessages; i++) {

                        System.out.println(
                                "\n===== MESSAGE "
                                + (i + 1)
                                + " =====");

                        System.out.print("Recipient: ");
                        String recipient =
                                input.nextLine();

                        System.out.print("Message: ");
                        String text =
                                input.nextLine();

                        Message message =
                                new Message(
                                        recipient,
                                        text,
                                        i);

                        System.out.println(
                                message.checkRecipientCell());

                        System.out.println(
                                message.checkMessageLength());

                        System.out.println("\n1. Send Message");
                        System.out.println("2. Disregard Message");
                        System.out.println("3. Store Message");

                        System.out.print("Choose option: ");
                        int action = input.nextInt();
                        input.nextLine();

                        System.out.println(
                                message.sentMessage(action));

                        manager.addMessage(
                                message,
                                action);

                        if (action == 1) {

                            System.out.println(
                                    message.printMessages());
                        }
                    }

                    break;

                case 2:
                    // Shows recently sent messages
                    System.out.println(manager.showRecentlySentMessages());
                    break;

                case 3:

                    int storedChoice;

                    do {

                        System.out.println(
                                "\n===== STORED MESSAGES =====");

                        System.out.println(
                                "1. Display Sender and Recipient");

                        System.out.println(
                                "2. Display Longest Message");

                        System.out.println(
                                "3. Search by Message ID");

                        System.out.println(
                                "4. Search by Recipient");

                        System.out.println(
                                "5. Delete by Message Hash");

                        System.out.println(
                                "6. Display Report");

                        System.out.println(
                                "7. Back");

                        System.out.print(
                                "Choose option: ");

                        storedChoice =
                                input.nextInt();

                        input.nextLine();

                        switch (storedChoice) {

                            case 1:

                                System.out.println(
                                        manager.displayStoredMessages());

                                break;

                            case 2:

                                System.out.println(
                                        "Longest Message:");

                                System.out.println(
                                        manager.getLongestMessage());

                                break;

                            case 3:

                                System.out.print(
                                        "Enter Message ID: ");

                                String id =
                                        input.nextLine();

                                System.out.println(
                                        manager.searchByMessageID(id));

                                break;

                            case 4:

                                System.out.print(
                                        "Enter Recipient: ");

                                String recipientSearch =
                                        input.nextLine();

                                System.out.println(
                                        manager.searchByRecipient(
                                                recipientSearch));

                                break;

                            case 5:
                                System.out.println("\n===== DELETE MESSAGE =====");
                                System.out.println("INSTRUCTIONS:");
                                System.out.println("1. Find the 'Message Hash' of the message you want to delete");
                                System.out.println("2. Copy the ENTIRE hash exactly as shown");
                                System.out.println("3. Enter it below");
                                System.out.println("");
                                System.out.print("Enter Message Hash: ");
                                
                                String hash = input.nextLine();
                                
                                if (manager.deleteMessageByHash(hash)) {
                                    System.out.println("\n Message successfully deleted.");
                                } else {
                                    System.out.println("\n Message hash not found.");
                                    System.out.println("Tips:");
                                    System.out.println("- Make sure you copied the ENTIRE hash");
                                    System.out.println("- Hashes are case-sensitive");
                                    System.out.println("- Try option 6 to see available hashes first");
                                }
                                break;

                            case 6:

                                System.out.println(
                                        manager.displayReport());

                                break;

                            case 7:

                                System.out.println(
                                        "Returning to Main Menu...");

                                break;

                            default:

                                System.out.println(
                                        "Invalid option.");
                        }

                    } while (storedChoice != 7);

                    break;

                case 4:

                    System.out.println(
                            "\nTotal Messages Sent: "
                            + Message.returnTotalMessages());

                    System.out.println("Goodbye.");
                    break;

                default:

                    System.out.println(
                            "Invalid menu choice.");
            }

        } while (choice != 4);

        input.close();
    }
}