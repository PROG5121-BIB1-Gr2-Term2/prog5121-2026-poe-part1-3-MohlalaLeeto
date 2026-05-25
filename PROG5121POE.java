/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package prog5121.prog5121poe;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class PROG5121POE {
    
    static Scanner scanner = new Scanner(System.in);

    static String firstName = "LEETO";
    static String lastName = "Mohlala";

    public static void main(String[] args) {
        
        
        LOGINCLASS login = new LOGINCLASS();

       
        int step = 1;

       
        while (step <= 5) {

            switch (step) {

                case 1:
                    System.out.print("Create username: ");
                    login.userName = scanner.nextLine();

                    if (login.checkUserName(login.userName)) {
                        System.out.println("Username successfully captured.");
                        step++;
                    } else {
                        System.out.println("Username is not correctly formatted; please ensure that your username has an underscore and is no more than five characters in length.");
                        System.out.println("Please try again.\n");
                    }
                    break;

                case 2:
                    System.out.print("Create a password: ");
                    login.password = scanner.nextLine();

                    if (login.checkPasswordComplexity(login.password)) {
                        System.out.println("Password successfully captured.");
                        step++;
                    } else {
                        System.out.println("Password is not correctly formatted; "
                                + "please ensure that your password consists of at least 8 characters, a capital letter, a number, and a special character.");
                        System.out.println("Please try again.\n");
                    }
                    break;

                case 3:
                    System.out.print("Enter your cell phone number (e.g. +27831234567): ");
                    login.cellPhoneNumber = scanner.nextLine();

                    if (login.checkCellPhoneNumber(login.cellPhoneNumber)) {
                        System.out.println("Cell phone number successfully captured.");
                        System.out.println(login.registerUser());
                        step++;
                    } else {
                        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
                        System.out.println("Please try again.\n");
                    }
                    break;

                case 4:
                    // Login part
                    System.out.print("\nEnter your username to login: ");
                    String loginUserName = scanner.nextLine();

                    System.out.print("Enter your password to login: ");
                    String loginPassword = scanner.nextLine();

                    boolean loginSuccessful = login.loginUser(loginUserName, loginPassword);

                    if (loginSuccessful) {
                        System.out.println(login.loginStatus(loginSuccessful, firstName, lastName));
                        step++;
                    } else {
                        System.out.println("Username or password incorrect. Please try again.\n");
                      
                    }
                    break;

                case 5:
                   
                    System.out.println("\nWelcome to QuickChat");

                    boolean executing = true;
                    int messageCount = 0;

                    while (executing) {
                        System.out.printf("\nChoose an option:\n");
                        System.out.printf("1. Send Message");
                        System.out.printf("2. Show recently sent messages\n");
                        System.out.printf("3. Quit\n");

                        int option = scanner.nextInt();
                        scanner.nextLine();

                        switch (option) {

                            case 1:
                                System.out.print("Enter the recipient cell phone number: ");
                                String recipient = scanner.nextLine();

                                System.out.print("Enter your message: ");
                                String messageText = scanner.nextLine();

                               
                                if (messageText.length() > 250) {
                                    System.out.println("Please enter a message of less than 250 characters.");
                                } else {
                                    messageCount++;
                                    System.out.println("Message is ready to be sent.");

                                    Message msg = new Message(messageCount, recipient, messageText);

                                    // Display recipient validation
                                    System.out.println(msg.checkRecipientCell());

                                    // Display message ID
                                    if (msg.checkMessageID()) {
                                        System.out.println("Message ID generated: " + msg.getMessageID());
                                    } else {
                                        System.out.println("Invalid message ID.");
                                    }

                                    // Display hash
                                    System.out.println("Message Hash: " + msg.getMessageHash());

                                   
                                    System.out.println(msg.sentMessage());
                                }
                                break;

                            case 2:
                                System.out.println("\nRecently sent messages:");
                                System.out.println(Message.printMessages());
                                break;

                            case 3:
                                System.out.println("Exiting QuickChat...");
                                executing = false;
                                break;

                            default:
                                System.out.println("Invalid option. Please choose 1, 2, or 3.");
                        }
                    }

                    System.out.println("Total number of messages sent: " + Message.returnTotalMessages());
                    step++;
                    break;
            }
        }

        scanner.close();
    }
}
    
    


        
       
 