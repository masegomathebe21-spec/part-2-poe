/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author Maesgo
 */
import java.util.ArrayList;
import java.util.Random;

public class Message {
    
    // Message details
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;
    
    // Maintains all message tracks
    private static int totalMessages = 0;
    
    // Stores message sent
    private static ArrayList<Message> sentMessages = new ArrayList<>();
    
    // Constructor
    public Message(String recipient, String message) {
        
        this.recipient = recipient;
        this.message = message;
        
        totalMessages++;
        this.messageNumber = totalMessages;
        
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }
    
    // Create a random 10-digit ID
    private String generateMessageID() {
        
        Random random = new Random();
        
        long number = Math.abs(random.nextLong() % 10000000000L);
        
        return String.format("%010d", number);
    }
    
    // Verifies if message ID is correct
    public boolean checkMessageID() {
        
        return messageID.length() == 10;
    }
    
    // Validates recipient number
    public String checkRecipientCell() {
        
        if (recipient.startsWith("+") && recipient.length() <= 13) {
            
            return "Cell number successfully captured!";
        }
        
        return "Cell number is incorrectly formatted";
    }
    
    // Creating message Hash
    public String createMessageHash() {
        
        String firstTwoDigits = messageID.substring(0, 2);
        
        String[] words = message.trim() .split("\\s+");
        
        String firstWord = words[0].toUpperCase();
        
        String lastWord = words[words.length -1].toUpperCase();
        
        return firstTwoDigits + ":" + messageNumber + ":" + firstWord + lastWord;
    }
    
    // Sends message if it is under 250 characters
    public String sentMessage() {
        
        if (message.length() >250) {
            
            return "Message exceeds 250 characters by " + (message.length() -250);
        }
        
        sentMessages.add(this);
        
        return "Message successfully sent.";
    }
    
    // Store the message
    public String storeMessage() {
        
        sentMessages.add(this);
        
        return "Message successfully stored.";
    }
    
    // Shows all sent message
    public static String printMessage() {
        
        if (sentMessages.isEmpty()) {
            
            return "No messages sent.";
        }
        
        String output = "";
        
        for (Message msg : sentMessages) {
            
            output += "Message ID: " + msg.messageID + "\n";
            output += "Message Hash: " + msg.messageHash + "\n";
            output += "Recipient: " + msg.recipient + "\n";
            output += "Message: " + msg.message + "\n";
            output += "--------------------------\n";
        }
        
        return output;
    }
    
    //Returns total messages sent
    public static int returnTotalMessages() {
        
        return totalMessages;
    } 
    
    // Recievers
    public String receiveMessageID() {
        
        return messageID;
    }
    
    public String receiveMessageHash() {
        
        return messageHash;
    }
    
    public String recieveRecipient() {
        
        return recipient;
    }
    
    public String recieveMessage() {
        
        return message;
    }
    
    public int recieveMessageNumber() {
        
        return messageNumber;
    }
    
    public static void main(String[] args) {
        
        Message msg1 = new Message("+27765460403", "Hello World");
        
        System.out.println(msg1.checkRecipientCell());
        System.out.println("Message ID: " + msg1.receiveMessageID());
        System.out.println("Message Hash: " + msg1.receiveMessageHash());
        System.out.println(msg1.sentMessage());
        
        System.out.println("\nAll Messages: ");
        System.out.println(Message.printMessage());
        
        System.out.println("Total Messages: " + Message.returnTotalMessages());
        
        
    }
}
        

