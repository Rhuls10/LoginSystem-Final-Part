package com.mycompany.poe_part3;

import java.util.ArrayList;

public class MessageManager {

    ArrayList<Message> sentMessages;
    ArrayList<Message> storedMessages;
    private ArrayList<Message> disregardedMessages;

    private ArrayList<String> messageHashes;
    private ArrayList<String> messageIDs;

    public MessageManager() {
        sentMessages = new ArrayList<>();
        storedMessages = new ArrayList<>();
        disregardedMessages = new ArrayList<>();
        messageHashes = new ArrayList<>();
        messageIDs = new ArrayList<>();
    }

    public void addMessage(Message message, int option) {
        messageHashes.add(message.getMessageHash());
        messageIDs.add(message.getMessageID());

        switch (option) {
            case 1:
                sentMessages.add(message);
                break;
            case 2:
                disregardedMessages.add(message);
                break;
            case 3:
                storedMessages.add(message);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    public String showRecentlySentMessages() {
        if (sentMessages.isEmpty()) {
            return "\nNo messages have been sent yet.";
        }
        
        StringBuilder output = new StringBuilder();
        output.append("\n========== RECENTLY SENT MESSAGES ==========\n");
        
        int startIndex = Math.max(0, sentMessages.size() - 5);
        int count = 1;
        
        for (int i = sentMessages.size() - 1; i >= startIndex; i--) {
            Message msg = sentMessages.get(i);
            output.append("\n--- Message ").append(count++).append(" ---\n");
            output.append("Message ID: ").append(msg.getMessageID()).append("\n");
            output.append("Recipient: ").append(msg.getRecipient()).append("\n");
            output.append("Message: ").append(msg.getMessage()).append("\n");
            output.append("Message Hash: ").append(msg.getMessageHash()).append("\n");
            output.append("----------------------------------------\n");
        }
        
        return output.toString();
    }

    public String displayStoredMessages() {
        if (sentMessages.isEmpty() && storedMessages.isEmpty()) {
            return "No messages found.";
        }

        StringBuilder output = new StringBuilder();
        
        if (!sentMessages.isEmpty()) {
            output.append("\n--- SENT MESSAGES ---\n");
            for (Message msg : sentMessages) {
                output.append("Sender: You\n");
                output.append("Recipient: ").append(msg.getRecipient()).append("\n\n");
            }
        }
        
        if (!storedMessages.isEmpty()) {
            output.append("--- STORED MESSAGES ---\n");
            for (Message msg : storedMessages) {
                output.append("Sender: Developer\n");
                output.append("Recipient: ").append(msg.getRecipient()).append("\n\n");
            }
        }

        return output.toString();
    }

    public String getLongestMessage() {
        String longest = "";

        for (Message msg : sentMessages) {
            if (msg.getMessage().length() > longest.length()) {
                longest = msg.getMessage();
            }
        }

        for (Message msg : storedMessages) {
            if (msg.getMessage().length() > longest.length()) {
                longest = msg.getMessage();
            }
        }

        if (longest.isEmpty()) {
            return "No messages available.";
        }

        return "Longest message (" + longest.length() + " chars): " + longest;
    }

    public String searchByMessageID(String id) {
        for (Message msg : sentMessages) {
            if (msg.getMessageID().equals(id)) {
                return "Recipient: " + msg.getRecipient() + "\nMessage: " + msg.getMessage();
            }
        }

        for (Message msg : storedMessages) {
            if (msg.getMessageID().equals(id)) {
                return "Recipient: " + msg.getRecipient() + "\nMessage: " + msg.getMessage();
            }
        }

        return "Message ID not found.";
    }

    public String searchByRecipient(String recipient) {
        StringBuilder result = new StringBuilder();
        boolean found = false;

        for (Message msg : sentMessages) {
            if (msg.getRecipient().equals(recipient)) {
                result.append("[SENT] ").append(msg.getMessage()).append("\n");
                found = true;
            }
        }

        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                result.append("[STORED] ").append(msg.getMessage()).append("\n");
                found = true;
            }
        }

        if (!found) {
            return "No messages found for recipient: " + recipient;
        }

        return result.toString();
    }

    public boolean deleteMessageByHash(String hash) {
        for (int i = 0; i < sentMessages.size(); i++) {
            if (sentMessages.get(i).getMessageHash().equalsIgnoreCase(hash)) {
                sentMessages.remove(i);
                System.out.println("Message deleted from Sent Messages.");
                return true;
            }
        }

        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).getMessageHash().equalsIgnoreCase(hash)) {
                storedMessages.remove(i);
                System.out.println("Message deleted from Stored Messages.");
                return true;
            }
        }

        return false;
    }

    public String displayReport() {
        if (sentMessages.isEmpty() && storedMessages.isEmpty()) {
            return "No messages available.";
        }

        StringBuilder report = new StringBuilder();
        report.append("\n========================================\n");
        report.append("           MESSAGE REPORT\n");
        report.append("========================================\n");
        
        if (!sentMessages.isEmpty()) {
            report.append("\n--- SENT MESSAGES (").append(sentMessages.size()).append(") ---\n");
            for (int i = 0; i < sentMessages.size(); i++) {
                Message msg = sentMessages.get(i);
                report.append("\nMessage #").append(i + 1).append("\n");
                report.append("Message ID: ").append(msg.getMessageID()).append("\n");
                report.append("Message Hash: ").append(msg.getMessageHash()).append("\n");
                report.append("Recipient: ").append(msg.getRecipient()).append("\n");
                report.append("Message: ").append(msg.getMessage()).append("\n");
                report.append("----------------------------------------\n");
            }
        }
        
        if (!storedMessages.isEmpty()) {
            report.append("\n--- STORED MESSAGES (").append(storedMessages.size()).append(") ---\n");
            for (int i = 0; i < storedMessages.size(); i++) {
                Message msg = storedMessages.get(i);
                report.append("\nMessage #").append(i + 1).append("\n");
                report.append("Message ID: ").append(msg.getMessageID()).append("\n");
                report.append("Message Hash: ").append(msg.getMessageHash()).append("\n");
                report.append("Recipient: ").append(msg.getRecipient()).append("\n");
                report.append("Message: ").append(msg.getMessage()).append("\n");
                report.append("----------------------------------------\n");
            }
        }

        return report.toString();
    }

    public int getTotalSentMessages() {
        return sentMessages.size();
    }

    public ArrayList<Message> getSentMessages() {
        return sentMessages;
    }

    public ArrayList<Message> getStoredMessages() {
        return storedMessages;
    }

    public ArrayList<Message> getDisregardedMessages() {
        return disregardedMessages;
    }
}