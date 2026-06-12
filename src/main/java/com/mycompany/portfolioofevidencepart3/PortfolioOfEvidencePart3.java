/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.portfolioofevidencepart3;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class PortfolioOfEvidencePart3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ===== PART 1: REGISTRATION =====
        System.out.println("=== Welcome to QuickChat ===");
        System.out.println("Please register to continue.");
        System.out.println();

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter cell phone number (e.g. +27831234567): ");
        String cellPhone = scanner.nextLine();

        LoginClass user = new LoginClass(username, password, cellPhone, firstName, lastName);
        System.out.println();
        System.out.println(user.registerUser());

        if (!user.checkUserName() || !user.checkPasswordComplexity() || !user.checkCellPhoneNumber()) {
            System.out.println("Registration unsuccessful. Please try again.");
            scanner.close();
            return;
        }

        // ===== PART 1: LOGIN =====
        System.out.println();
        System.out.println("=== Please Login ===");

        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();

        System.out.println();
        System.out.println(user.returnLoginStatus(loginUsername, loginPassword));

        if (!user.loginUser(loginUsername, loginPassword)) {
            System.out.println("Login failed. Exiting.");
            scanner.close();
            return;
        }

        // ===== PART 2 & 3: MESSAGING =====
        System.out.println();
        System.out.println("Welcome to QuickChat.");

        // Load test data and stored messages from JSON file
        Message.loadTestData();
        Message.loadStoredMessages();

        System.out.print("How many messages would you like to send? ");
        int numMessages = Integer.parseInt(scanner.nextLine().trim());

        int i = 0;
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("--- QuickChat Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Stored Messages");
            System.out.println("4) Quit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    if (i >= numMessages) {
                        System.out.println("You have reached your message limit.");
                    } else {
                        System.out.println();
                        System.out.println("--- Message " + (i + 1) + " of " + numMessages + " ---");

                        System.out.print("Enter recipient number (with international code): ");
                        String recipient = scanner.nextLine();

                        System.out.print("Enter message: ");
                        String messageText = scanner.nextLine();

                        Message msg = new Message(recipient, messageText, i + 1);

                        System.out.println(msg.checkRecipientCell());

                        String lengthCheck = msg.checkMessageLength();
                        System.out.println(lengthCheck);

                        if (!lengthCheck.equals("Message ready to send.")) {
                            System.out.println("Please re-enter your message.");
                        } else {
                            System.out.println("Message ID generated: " + msg.getMessageID());
                            System.out.println("Message Hash: " + msg.getMessageHash());
                            System.out.println("Recipient: " + msg.getRecipient());
                            System.out.println("Message: " + msg.getMessageText());

                            System.out.println();
                            System.out.println("1) Send Message");
                            System.out.println("2) Disregard Message");
                            System.out.println("3) Store Message to send later");
                            System.out.print("Choose: ");
                            int action = Integer.parseInt(scanner.nextLine().trim());
                            System.out.println(msg.SentMessage(action));
                            i++;
                        }
                    }
                    break;

                case "2":
                    if (Message.returnTotalMessages() == 0) {
                        System.out.println("No messages sent yet.");
                    } else {
                        System.out.println();
                        System.out.println("--- Recently Sent Messages ---");
                        System.out.println(Message.printMessages());
                    }
                    break;

                // ===== PART 3: STORED MESSAGES MENU =====
                case "3":
                    boolean storeRunning = true;
                    while (storeRunning) {
                        System.out.println();
                        System.out.println("--- Stored Messages Menu ---");
                        System.out.println("a) Display sender and recipient of all stored messages");
                        System.out.println("b) Display longest stored message");
                        System.out.println("c) Search for a message by ID");
                        System.out.println("d) Search messages for a particular recipient");
                        System.out.println("e) Delete a message using message hash");
                        System.out.println("f) Display full report of all stored messages");
                        System.out.println("g) Back to main menu");
                        System.out.print("Choose: ");
                        String opt = scanner.nextLine().trim();

                        switch (opt) {
                            case "a":
                                if (Message.returnTotalMessages() == 0 && Message.getTotalStoredMessages() == 0) {
                                    System.out.println("No messages available.");
                                } else {
                                    for (int j = 0; j < Message.returnTotalMessages(); j++) {
                                        System.out.println("Sender: " + firstName + " " + lastName + " | Recipient: " + Message.getSentRecipients()[j]);
                                    }
                                    for (int j = 0; j < Message.getTotalStoredMessages(); j++) {
                                        System.out.println("Sender: " + firstName + " " + lastName + " | Recipient: " + Message.getStoredRecipients()[j]);
                                    }
                                    for (int j = 0; j < Message.getTotalDisregardedMessages(); j++) {
                                        System.out.println("Sender: " + firstName + " " + lastName + " | Recipient: " + Message.getDisregardedRecipients()[j]);
                                    }
                                }
                                break;

                            case "b":
                                String longest = "";
                                for (int j = 0; j < Message.returnTotalMessages(); j++) {
                                    if (Message.getSentMessages()[j].length() > longest.length()) {
                                        longest = Message.getSentMessages()[j];
                                    }
                                }
                                for (int j = 0; j < Message.getTotalStoredMessages(); j++) {
                                    if (Message.getStoredMessages()[j].length() > longest.length()) {
                                        longest = Message.getStoredMessages()[j];
                                    }
                                }
                                for (int j = 0; j < Message.getTotalDisregardedMessages(); j++) {
                                    if (Message.getDisregardedMessages()[j].length() > longest.length()) {
                                        longest = Message.getDisregardedMessages()[j];
                                    }
                                }
                                if (longest.equals("")) {
                                    System.out.println("No messages available.");
                                } else {
                                    System.out.println("Longest message: " + longest);
                                }
                                break;

                            case "c":
                                System.out.print("Enter Message ID to search: ");
                                String searchID = scanner.nextLine().trim();
                                boolean foundID = false;
                                for (int j = 0; j < Message.returnTotalMessages(); j++) {
                                    if (Message.getSentIDs()[j].equals(searchID)) {
                                        System.out.println("Recipient: " + Message.getSentRecipients()[j]);
                                        System.out.println("Message: " + Message.getSentMessages()[j]);
                                        foundID = true;
                                    }
                                }
                                for (int j = 0; j < Message.getTotalStoredMessages(); j++) {
                                    if (Message.getStoredIDs()[j].equals(searchID)) {
                                        System.out.println("Recipient: " + Message.getStoredRecipients()[j]);
                                        System.out.println("Message: " + Message.getStoredMessages()[j]);
                                        foundID = true;
                                    }
                                }
                                if (!foundID) {
                                    System.out.println("Message ID not found.");
                                }
                                break;

                            case "d":
                                System.out.print("Enter recipient number: ");
                                String searchRecipient = scanner.nextLine().trim();
                                boolean foundRecipient = false;
                                for (int j = 0; j < Message.returnTotalMessages(); j++) {
                                    if (Message.getSentRecipients()[j].equals(searchRecipient)) {
                                        System.out.println(Message.getSentMessages()[j]);
                                        foundRecipient = true;
                                    }
                                }
                                for (int j = 0; j < Message.getTotalStoredMessages(); j++) {
                                    if (Message.getStoredRecipients()[j].equals(searchRecipient)) {
                                        System.out.println(Message.getStoredMessages()[j]);
                                        foundRecipient = true;
                                    }
                                }
                                if (!foundRecipient) {
                                    System.out.println("No messages found for that recipient.");
                                }
                                break;

                            case "e":
                                System.out.print("Enter message hash to delete: ");
                                String deleteHash = scanner.nextLine().trim();
                                boolean deleted = false;
                                for (int j = 0; j < Message.returnTotalMessages(); j++) {
                                    if (Message.getSentHashes()[j].equals(deleteHash)) {
                                        System.out.println("Message: \"" + Message.getSentMessages()[j] + "\" successfully deleted.");
                                        Message.deleteSentMessage(j);
                                        deleted = true;
                                        break;
                                    }
                                }
                                for (int j = 0; j < Message.getTotalStoredMessages(); j++) {
                                    if (Message.getStoredHashes()[j].equals(deleteHash)) {
                                        System.out.println("Message: \"" + Message.getStoredMessages()[j] + "\" successfully deleted.");
                                        Message.deleteStoredMessage(j);
                                        deleted = true;
                                        break;
                                    }
                                }
                                if (!deleted) {
                                    System.out.println("Hash not found.");
                                }
                                break;

                            case "f":
                                if (Message.returnTotalMessages() == 0 && Message.getTotalStoredMessages() == 0 && Message.getTotalDisregardedMessages() == 0) {
                                    System.out.println("No messages available.");
                                } else {
                                    System.out.println();
                                    System.out.println("--- Full Message Report ---");
                                    for (int j = 0; j < Message.returnTotalMessages(); j++) {
                                        System.out.println("Message Hash: " + Message.getSentHashes()[j]);
                                        System.out.println("Recipient: " + Message.getSentRecipients()[j]);
                                        System.out.println("Message: " + Message.getSentMessages()[j]);
                                        System.out.println("----------");
                                    }
                                    for (int j = 0; j < Message.getTotalStoredMessages(); j++) {
                                        System.out.println("Message Hash: " + Message.getStoredHashes()[j]);
                                        System.out.println("Recipient: " + Message.getStoredRecipients()[j]);
                                        System.out.println("Message: " + Message.getStoredMessages()[j]);
                                        System.out.println("----------");
                                    }
                                    for (int j = 0; j < Message.getTotalDisregardedMessages(); j++) {
                                        System.out.println("Message Hash: " + Message.getDisregardedHashes()[j]);
                                        System.out.println("Recipient: " + Message.getDisregardedRecipients()[j]);
                                        System.out.println("Message: " + Message.getDisregardedMessages()[j]);
                                        System.out.println("----------");
                                    }
                                }
                                break;

                            case "g":
                                storeRunning = false;
                                break;

                            default:
                                System.out.println("Invalid option. Please try again.");
                        }
                    }
                    break;

                case "4":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println();
        System.out.println("Total messages sent: " + Message.returnTotalMessages());
        System.out.println();
        System.out.println(Message.printMessages());

        System.out.println("Goodbye!");
        scanner.close();
    }
}

    
