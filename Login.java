/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

/**
 *
 * @author Maesgo
 */
import java.util.Scanner;

public class Login {
    
    private String savedUsername;
    private String savedPassword;
    private String firstName;
    
    public static void main(String[] args) {
        
        Login login = new Login();
        login.registerAndLogin();
    }
    
    public static void registerAndLogin() {
        Scanner input = new Scanner(System.in);
        
        // ===REGISTERING===
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();
        
        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();
        
        System.out.print("Create a username (5+ chars and '_'): ");
        String savedUsername = input.nextLine();
        if (savedUsername.length() <5 || !savedUsername.contains("_")) {
            System.out.println("Invalid password. Existing. ");
            return;
        }
        
        System.out.print("Create password (8+ chars; capital, number, special): ");
        String savedPassword = input.nextLine();
        if (!isValidPassword(savedPassword)) {
            System.out.println("Invalid password. Existing. ");
            return;
        }
        
        System.out.println("\n---NOW LOGIN---");
        
        // ===LOGGING IN===
        System.out.print("Enter your username: ");
        String username = input.nextLine();
        
        System.out.print("Enter your password: ");
        String password = input.nextLine();
        
        // ===CHECK LOGIN===
        if (username.equals(savedUsername) && password.equals(savedPassword)) {
            System.out.println("TRUE");
            System.out.println("Welcome " + firstName + ", it is great to see you again");
        } else {
            System.out.println("FALSE");
            System.out.println("Incorrect password or username, please try again");
        }
        
        input.close();
    }
    
    public boolean loginUser(String username, String password) {
        return 
                username.equals(savedUsername) && password.equals(savedPassword);
    }
       
    public static boolean isValidPassword(String password) {
        return password.length() >=8
                && password.matches(".*[A-Z].*")
                && password.matches(".*\\d.*")
                && password.matches(".*[!@$%^&*()].*");
    }
}
        
        
    
