/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat_poe_p3;
import java.util.Scanner;
/**
 *
 * @author katle
 */
public class QUICKCHAT_POE_P3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        //Counters
        int sentIndex = 0;
        int storedIndex = 0;
        int disregardIndex = 0;
         int choice = 0;
         
        //Arrays
        String [] sentMessages = new String[10];
        String [] storedMessages = new String[10];
        String [] disregardMessages = new String[10];
        
        String[]messageHashes = new String[10];
        String[] messageIDs = new String[10];
        String[] recipients = new String[10];
        
        System.out.println("Welcome to QuickChat");
        
        //loop
        while (choice != 3) {
            System.out.println("\n===MENU===");
           
            //Recipient inputs
                    System.out.println("Enter recipient cell: ");
                    String recipient = scanner.nextLine();
                
                    System.out.print("Enter message: ");
                   message = scanner.nextLine();
                    //Recipient inputs
                    System.out.println("Enter recipient cell: ");
                    recipient = scanner.nextLine();

            
            System.out.print("Choose option: ");
            options = scanner.nextInt();
            scanner.nextLine();
            
            //first option
            if (choice == 1){
                
                    //Recipient inputs
                    System.out.println("Enter recipient cell: ");
                    String recipient = scanner.nextLine();
                
                    System.out.print("Enter message: ");
                    String message = scanner.nextLine();
                    
                    //Message validation
                    if(message.length() <= 250){
                       
                        //Message Id
                        String messageID = "MSG" + (sentIndex + 1);
                        
                        //Message hash
                        String messageHash = recipient.charAt(0) + "" + (sentIndex + 1);
                        
                        int option = scanner.nextInt();
                        scanner.nextLine();
             if (option == 1){
                 sentMessages[sentIndex] = message;
                 
                 recipients[sentIndex] = recipient;
                 
                 messageHashes[sentIndex] = messageHash;
                 
                 messageIDs[sentIndex] = messageID;
                
                 sentIndex++;
                 
                 System.out.println("\nMesssage sent successfully!");
                 
                 System.out.println("Message ID:" + messageID);
                 
                 System.out.println("Message Hash: " + messageHash);
                            
            //Disregard Message
             } else if (option == 2){
                 
                 disregardMessages[disregardIndex] = message;
                 disregardIndex++;
                 
                 System.out.println("Message disregarded");
            
                 //Stored messages      
             }else if (option == 3){
                 storedMessages[storedIndex] = message;
                 storedIndex++;
                         
                 System.out.println("Message stored");
             }
             else {
                 System.out.println("Invalid option.");
             }
        } else {
              System.out.println("Message exceeds 250 characters.");
        }
    }
        //option 2
            else if (choice == 2){
                System.out.println("COMING SOON!");
            }
            //option 3
            else if (choice == 3){
                System.out.println("Goodbye!");
            }
        //Option 4
            else if (choice == 4){
                System.out.println("====STORED MESSAGES====");
                
                //Dsplay messages
                for(int i = 0; i < sentIndex; i++){
                    
                    System.out.println("Message ID: " + messageIDs[i]);
                    
                    System.out.println("Message Hash: " + messageHashes[i]);
                    
                    System.out.println("Recipient: " + recipients[i]);
                }
            }
            else {
                System.out.println("Invalid option.");
            }
        }
        scanner.close();
}
}

