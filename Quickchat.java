/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author Maesgo
 */
import java.util.Scanner;

public class Quickchat {
    
    private final Scanner scanner = new Scanner(System.in);
    
    public void startChat() {
        System.out.println("QuickChat started! You're now logged in");
        
        System.out.println("How many messages are you planning on sending? ");
        
        int totalMessagesToSend = scanner.nextInt();
        
        scanner.nextLine(); //clear newLine
        
        int userChoice;
        
        do{
            System.out.println("\n---QuickChat Menu---");
            System.out.println("1. Compose a new message");
            System.out.print("2. View sent messages");
            System.out.println("3. Exit the app");
            System.out.println("Pick an option: ");
            
            userChoice = scanner.nextInt();
            scanner.nextLine();
            
            switch (userChoice) {
                
                case 1:
                    //Loop through and send each message
                    for (int i = 0; i < totalMessagesToSend; i++) {
                        
                        System.out.print("Enter recipient's number: ");
                        String recipientNumber = scanner.nextLine();
                        
                        System.out.print("Type your message here: ");
                        String messageText = scanner.nextLine();
                        
                        Message newMessage = 
                                new Message(recipientNumber, messageText);
                        
                        //Check if number is valid
                        String numberCheck = 
                                newMessage.checkRecipientCell();
                        
                        System.out.println(numberCheck);
                        
                        //Chcek ID and send if all is good
                        if (newMessage.checkMessageID()) {
                        String sendStatus = 
                                newMessage.sentMessage();
                        
                        System.out.println(sendStatus);
                        
                        if (sendStatus.equals("Message sent")) {
                            
                            System.out.println("\n--- Message Details ---");
                            
                            System.out.println(
                                    "ID: " 
                                            + newMessage.getMessageID());
                            
                            System.out.println(
                                    "Hash: " 
                                            + newMessage.getMessageHash());
                            
                            System.out.println(
                                    "TO: " 
                                            + newMessage.getRecipient());
                            
                            System.out.println(
                                    "Content: " 
                                            + newMessage.getMessage());
                        }
                        
                    } else {
                            
                            System.out.println(
                                    "Oops, something wnet wrong with the message ID.");
                            }
                    }
            
                    break;
            
                case 2: 
            
                    System.out.println("\n--- Sent Messages ---");
            
                    System.out.println(Message.printMessages());
            
                    break;
            
                case 3:
            
                    System.out.println(
                    "Thanks for using QuickChat." + "See you next time!");
                    break;
                    
                default:
                    
            System.out.println(
                    "That is not a valid option. Try again.");
        }
        
    } while (userChoice != 3);
        
        //Display final count
        System.out.println(
                "\nAll done! You've sent a total of " + Message.returnTotalMessages() + "message(s).");
        
        scanner.close();
    }
    public static void main(String[] args) {
        
        Quickchat chat = new Quickchat();
        
        chat.startChat();
    }
}
    

