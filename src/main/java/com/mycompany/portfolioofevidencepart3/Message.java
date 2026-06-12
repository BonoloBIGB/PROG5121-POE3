/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.portfolioofevidencepart3;

import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 *
 * @author Student
 */

public class Message {
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String messageText;
    private String messageHash;
    private String flag;

    private static String[] sentMessages = new String[100];
    private static String[] sentRecipients = new String[100];
    private static String[] sentHashes = new String[100];
    private static String[] sentIDs = new String[100];
    private static int totalMessagesSent = 0;

    private static String[] storedMessages = new String[100];
    private static String[] storedRecipients = new String[100];
    private static String[] storedHashes = new String[100];
    private static String[] storedIDs = new String[100];
    private static int totalStoredMessages = 0;

    private static String[] disregardedMessages = new String[100];
    private static String[] disregardedRecipients = new String[100];
    private static String[] disregardedHashes = new String[100];
    private static String[] disregardedIDs = new String[100];
    private static int totalDisregardedMessages = 0;

    // All message hashes and IDs arrays
    private static String[] allMessageHashes = new String[100];
    private static String[] allMessageIDs = new String[100];
    private static int totalAllMessages = 0;

    public Message(String recipient, String messageText, int messageNumber) {
        this.messageID = generateMessageID();
        this.numMessagesSent = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = createMessageHash();
    }

    // Getters
    public String getMessageID() { return messageID; }
    public int getNumMessagesSent() { return numMessagesSent; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public String getFlag() { return flag; }
    public static int getTotalMessagesSent() { return totalMessagesSent; }
    public static int getTotalStoredMessages() { return totalStoredMessages; }
    public static int getTotalDisregardedMessages() { return totalDisregardedMessages; }
    public static int getTotalAllMessages() { return totalAllMessages; }
    public static String[] getSentMessages() { return sentMessages; }
    public static String[] getSentRecipients() { return sentRecipients; }
    public static String[] getSentHashes() { return sentHashes; }
    public static String[] getSentIDs() { return sentIDs; }
    public static String[] getStoredMessages() { return storedMessages; }
    public static String[] getStoredRecipients() { return storedRecipients; }
    public static String[] getStoredHashes() { return storedHashes; }
    public static String[] getStoredIDs() { return storedIDs; }
    public static String[] getDisregardedMessages() { return disregardedMessages; }
    public static String[] getDisregardedRecipients() { return disregardedRecipients; }
    public static String[] getDisregardedHashes() { return disregardedHashes; }
    public static String[] getDisregardedIDs() { return disregardedIDs; }
    public static String[] getAllMessageHashes() { return allMessageHashes; }
    public static String[] getAllMessageIDs() { return allMessageIDs; }

    /**
     * Generates a random 10-digit message ID.
     */
    private String generateMessageID() {
        long id = (long)(Math.random() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    /**
     * Checks that message ID is no more than 10 characters.
     */
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    /**
     * Checks recipient cell number: must start with + and contain international code.
     * Reference: https://eur03.safelinks.protection.outlook.com/?url=https%3A%2F%2Fwww.oreilly.com%2Flibrary%2Fview%2Fregular-expressions-cookbook%2F9781449327453%2Fch04s03.html&data=05%7C02%7Cst10527039%40rcconnect.edu.za%7C31816199ead9447e887508dec8addfab%7Ce10c8f44f469448fbc0dd781288ff01b%7C0%7C0%7C639168846321469917%7CUnknown%7CTWFpbGZsb3d8eyJFbXB0eU1hcGkiOnRydWUsIlYiOiIwLjAuMDAwMCIsIlAiOiJXaW4zMiIsIkFOIjoiTWFpbCIsIldUIjoyfQ%3D%3D%7C0%7C%7C%7C&sdata=V4U%2F9Ols4hKOFuKlXUlcZYseUIMwJOjVqYGukFHkeRo%3D&reserved=0
     */
    public String checkRecipientCell() {
        if (recipient != null && recipient.startsWith("+")) {
            String numberOnly = recipient.substring(1);
            if (numberOnly.matches("\\d+") && numberOnly.length() <= 11) {
                return "Cell phone number successfully captured.";
            }
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    /**
     * Creates the message hash:
     * First 2 digits of ID + ":" + message number + ":" + first word + last word (uppercase).
     * Example: 00:0:HITONIGHT
     */
    public String createMessageHash() {
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String idPrefix = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        return (idPrefix + ":" + numMessagesSent + ":" + firstWord + lastWord).toUpperCase();
    }

    /**
     * Checks that message does not exceed 250 characters.
     */
    public String checkMessageLength() {
        if (messageText == null) return "Message exceeds 250 characters by 250; please reduce the size.";
        int len = messageText.length();
        if (len <= 250) {
            return "Message ready to send.";
        }
        return "Message exceeds 250 characters by " + (len - 250) + "; please reduce the size.";
    }

    /**
     * Allows user to send, store, or disregard the message.
     * action: 1 = Send, 2 = Disregard, 3 = Store
     */
    public String SentMessage(int action) {
        // Add to all hashes and IDs arrays
        allMessageHashes[totalAllMessages] = messageHash;
        allMessageIDs[totalAllMessages] = messageID;
        totalAllMessages++;

        switch (action) {
            case 1:
                this.flag = "Sent";
                sentMessages[totalMessagesSent] = messageText;
                sentRecipients[totalMessagesSent] = recipient;
                sentHashes[totalMessagesSent] = messageHash;
                sentIDs[totalMessagesSent] = messageID;
                totalMessagesSent++;
                return "Message successfully sent.";
            case 2:
                this.flag = "Disregard";
                disregardedMessages[totalDisregardedMessages] = messageText;
                disregardedRecipients[totalDisregardedMessages] = recipient;
                disregardedHashes[totalDisregardedMessages] = messageHash;
                disregardedIDs[totalDisregardedMessages] = messageID;
                totalDisregardedMessages++;
                return "Press 0 to delete the message.";
            case 3:
                this.flag = "Stored";
                storedMessages[totalStoredMessages] = messageText;
                storedRecipients[totalStoredMessages] = recipient;
                storedHashes[totalStoredMessages] = messageHash;
                storedIDs[totalStoredMessages] = messageID;
                totalStoredMessages++;
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }

    /**
     * Deletes a sent message by index using index shifting.
     */
    public static void deleteSentMessage(int index) {
        for (int i = index; i < totalMessagesSent - 1; i++) {
            sentMessages[i] = sentMessages[i + 1];
            sentRecipients[i] = sentRecipients[i + 1];
            sentHashes[i] = sentHashes[i + 1];
            sentIDs[i] = sentIDs[i + 1];
        }
        totalMessagesSent--;
    }

    /**
     * Deletes a stored message by index using index shifting.
     */
    public static void deleteStoredMessage(int index) {
        for (int i = index; i < totalStoredMessages - 1; i++) {
            storedMessages[i] = storedMessages[i + 1];
            storedRecipients[i] = storedRecipients[i + 1];
            storedHashes[i] = storedHashes[i + 1];
            storedIDs[i] = storedIDs[i + 1];
        }
        totalStoredMessages--;
    }

    /**
     * Prints all sent messages in order:
     * Message ID, Message Hash, Recipient, Message
     */
    public static String printMessages() {
        if (totalMessagesSent == 0) return "No messages sent.";
        String result = "";
        for (int i = 0; i < totalMessagesSent; i++) {
            result += "Message ID: " + sentIDs[i] + "\n";
            result += "Message Hash: " + sentHashes[i] + "\n";
            result += "Recipient: " + sentRecipients[i] + "\n";
            result += "Message: " + sentMessages[i] + "\n\n";
        }
        return result;
    }

    /**
     * Returns total number of messages sent.
     */
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    /**
     * Pre-loads the 5 test data messages into arrays as required by assignment.
     */
    public static void loadTestData() {
        // Message 1 - Sent
        Message msg1 = new Message("+27834557896", "Did you get the cake?", 1);
        msg1.SentMessage(1);

        // Message 2 - Stored
        Message msg2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", 2);
        msg2.SentMessage(3);

        // Message 3 - Disregard
        Message msg3 = new Message("+27834484567", "Yohoooo, I am at your gate.", 3);
        msg3.SentMessage(2);

        // Message 4 - Sent
        Message msg4 = new Message("0838884567", "It is dinner time!", 4);
        msg4.SentMessage(1);

        // Message 5 - Stored
        Message msg5 = new Message("+27838884567", "Ok, I am leaving without you.", 5);
        msg5.SentMessage(3);
    }

    /**
     * Stores the message to a JSON file.
     * Research: https://eur03.safelinks.protection.outlook.com/?url=https%3A%2F%2Fcode.google.com%2Farchive%2Fp%2Fjson-simple%2F&data=05%7C02%7Cst10527039%40rcconnect.edu.za%7C31816199ead9447e887508dec8addfab%7Ce10c8f44f469448fbc0dd781288ff01b%7C0%7C0%7C639168846321509302%7CUnknown%7CTWFpbGZsb3d8eyJFbXB0eU1hcGkiOnRydWUsIlYiOiIwLjAuMDAwMCIsIlAiOiJXaW4zMiIsIkFOIjoiTWFpbCIsIldUIjoyfQ%3D%3D%7C0%7C%7C%7C&sdata=bLR7gZRwekWGxwlO5KlPfk0%2BsxaY2M94iyFw%2BjUZbUs%3D&reserved=0
     */
    public void storeMessage() {
        String jsonEntry = "{"
                + "\"messageID\":\"" + messageID + "\","
                + "\"numMessagesSent\":" + numMessagesSent + ","
                + "\"recipient\":\"" + recipient + "\","
                + "\"message\":\"" + messageText + "\","
                + "\"messageHash\":\"" + messageHash + "\","
                + "\"flag\":\"" + flag + "\""
                + "}";

        FileWriter file = null;
        try {
            file = new FileWriter("storedMessages.json", true);
            file.write(jsonEntry);
            file.write(System.lineSeparator());
            file.close();
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    /**
     * Reads stored messages from JSON file into the storedMessages array.
     * Research: https://eur03.safelinks.protection.outlook.com/?url=https%3A%2F%2Fwww.baeldung.com%2Fjava-bufferedreader&data=05%7C02%7Cst10527039%40rcconnect.edu.za%7C31816199ead9447e887508dec8addfab%7Ce10c8f44f469448fbc0dd781288ff01b%7C0%7C0%7C639168846321536453%7CUnknown%7CTWFpbGZsb3d8eyJFbXB0eU1hcGkiOnRydWUsIlYiOiIwLjAuMDAwMCIsIlAiOiJXaW4zMiIsIkFOIjoiTWFpbCIsIldUIjoyfQ%3D%3D%7C0%7C%7C%7C&sdata=Ph%2FxZoEqNuQmmyYN8NQ7CcTJz1lt7D3AVLO59k6rvUw%3D&reserved=0
     */
    public static void loadStoredMessages() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("storedMessages.json"));
            String line;
            while ((line = reader.readLine()) != null) {
                String id = extractValue(line, "messageID");
                String recipient = extractValue(line, "recipient");
                String message = extractValue(line, "message");
                String hash = extractValue(line, "messageHash");

                if (message != null && recipient != null) {
                    storedMessages[totalStoredMessages] = message;
                    storedRecipients[totalStoredMessages] = recipient;
                    storedHashes[totalStoredMessages] = hash;
                    storedIDs[totalStoredMessages] = id;
                    totalStoredMessages++;
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("No stored messages file found.");
        }
    }

    /**
     * Helper method to extract a value from a JSON string.
     */
    private static String extractValue(String json, String key) {
        String search = "\"" + key + "\":\"";
        int start = json.indexOf(search);
        if (start == -1) return null;
        start += search.length();
        int end = json.indexOf("\"", start);
        if (end == -1) return null;
        return json.substring(start, end);
    }
}
    

