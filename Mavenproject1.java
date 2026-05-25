/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author Maesgo
 */
import java.util.Scanner;

public class Mavenproject1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        if (login.loginUser(username, password)) {
            System.out.println("TRUE");
            System.out.println("WELCOME TO QUICKCHAT!");
        } else {
            System.out.println("FALSE");
            System.out.println("Username or password incorrect.");
        }
        
        scanner.close();
    }
}
