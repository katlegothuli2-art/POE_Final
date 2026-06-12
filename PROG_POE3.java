/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.prog_poe3;

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author katle
 */
public class PROG_POE3 {

    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        
     class Login {
            //Details of the user

            private String firstName;
            private String lastName;
            private String username;
            private String password;
            private String cellPhoneNumber;

            public Login(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
                this.firstName = firstName;
                this.lastName = lastName;
                this.username = username;
                this.password = password;
                this.cellPhoneNumber = cellPhoneNumber;
            }

            public boolean checkusername() {
                return username.contains("_") && username.length() <= 5;
            }
            
            
            public boolean checkpasswordcomplexity() {
                boolean hasCapital = false;
                boolean hasNumber = false;
                boolean hasSpecial = false;

                for (int i = 0; i < password.length(); i++) {
                    char character = password.charAt(i);

                    if (Character.isUpperCase(character)) {
                        hasCapital = true;
                    }
                    if (Character.isDigit(character)) {
                        hasNumber = true;
                    }
                    if (!Character.isLetterOrDigit(character)) {
                        hasSpecial = true;
                    }
                }
                if (password.length() >= 8 && hasCapital && hasNumber && hasSpecial) {
                    return true;
                } else {
                    return false;
                }
            }

            public boolean checkCellPhoneNumber() {
                if (Pattern.matches("^\\+27\\d{9}$", cellPhoneNumber)) {
                    return true;
                } else {
                    return false;
                }
            }
            //Register the user

            public String registerUser() {
               
                if (!checkusername()) {
                    
                   return "Username is not correctly formatted." + "It must contain an underscore and" + "be more than 5 characters.";
                } else if (!checkpasswordcomplexity()) {
                    
                    return "Password is not correctly formatted." + "It must conatin 8 characters, a " + "capital letter, number and special character.";
                } else if (!checkCellPhoneNumber()) {
                   
                    return "Cell phone number is incorrectly formatted.";
                } else {
                   
                    return "User registered successfully.";
                }
            }
            //login details

            public boolean loginUser(String enteredusername, String enteredpassword) {
                return enteredusername.equals(username) && enteredpassword.equals(password);
            }
            //Return login message

            public String returnLoginStatus(boolean loginStatus) {
                if (loginStatus) {
                    return "Welcome" + firstName + " " + lastName + ", it is great to see you.";
                } else {
                    return "Username or password is incorrect";
                }
            }

            class Message {
                //message details Encapsulation "private"

                private final String messageID;
                private final String recipient;
                private final String message;
                private final String messageHash;

                //constructors
                public Message(String messageID, String recipient, String message, String messageHash) {
                    this.messageID = messageID;
                    this.recipient = recipient;
                    this.message = message;

                    //Creates message hash
                    this.messageHash = createmessageHash();
                }
                //Checks if recipient number is correct

                public boolean checkrecipientNumber() {
                    return recipient.startsWith("+27") && recipient.length() == 12;
                }

                //Checks if message is not more than 250 char
                public boolean checkMessageLength() {
                    return message.length() <= 250;
                }
                //Create Message hash

                public String createMessageHash() {

                    String firstTwo = messageID.substring(0, 2);
                    String[] words = message.split(" ");
                    String firstWord = words[0].toUpperCase();
                    String lastWord = words[words.length - 1].toUpperCase();

                    return firstTwo + ":" + firstWord + ":" + lastWord;
                }
                //Return message ID

                public String getRecipient() {
                    return recipient;
                }

                //Returns message text
                public String getMessage() {
                    return message;
                }
                //Returns message hash

                public String getMessageHash() {
                    return messageHash;
                }

                //Shows message information
                public String printMessage() {
                    return "Message ID: " + messageID + "Message Hash: " + messageHash + "Recipient: " + recipient + "Message: " + message;
                }

                public class QuickChat {

                    public static void main(String[] args) {
                        Scanner scanner = new Scanner(System.in);

                        //Counters
                        int sentIndex = 0;
                        int storedIndex = 0;
                        int disregardIndex = 0;
                        int choice = 0;

                        //Arrays
                        String[] sentMessages = new String[10];
                        String[] storedMessages = new String[10];
                        String[] disregardMessages = new String[10];

                        String[] messageHashes = new String[10];
                        String[] messageIDs = new String[10];
                        String[] recipients = new String[10];

                        System.out.println("====QUICKCHAT REGISTRATION MENU====");

                        System.out.print("Enter first name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Enter last name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Enter username: ");
                        String username = scanner.nextLine();

                        System.out.print("Enter password");
                        String password = scanner.nextLine();

                        System.out.print("Enter cell phone number (+27): ");
                        String cellPhoneNumber = scanner.nextLine();

                        //Create login object
                        Login user = new Login(firstName, lastName, username, password, cellPhoneNumber);

                        //Show registration results
                        System.out.println(user.registerUser());

                        System.out.println("====LOGIN====");

                        System.out.print("Enter username: ");
                        String loginUsername = scanner.nextLine();

                        System.out.print("Enter password: ");
                        String loginPassword = scanner.nextLine();

                        //Check login details
                        boolean loginStatus = user.loginUser(loginUsername, loginPassword);

                        //Displays login message
                        System.out.println(user.returnLoginStatus(loginStatus));

                        //if statements makes sure it runs if login is successful
                        if (loginStatus) {

                           // int choice = 0;

                            while (choice != 3) {
                                System.out.println("====QUICKCHAT MENU====");

                                System.out.println("1.Send Message: ");
                                System.out.println("2.Display Message: ");
                                System.out.println("3.Quit");

                                System.out.println("Choose options: ");

                                choice = scanner.nextInt();
                                input.nextLine();

                                if (choice == 1) {

                                    System.out.print("Enter recipient number(+27): ");
                                    String recipientNumber = scanner.nextLine();

                                    System.out.print("Enter your message: ");
                                    String message = scanner.nextLine();

                                    //Generates message ID
                                    String messageID = "MSG" +(sentCount + 1);

                                    //Creates message object
                                    Message newMessage = newMessage(messageID, recipientNumber, message);

                                    //Checks recipient number
                                    if (!newMessage.checkrecipientNumber()) {

                                        System.out.println("Recipient number is incorrectly formatted.");
                                    } 
                                         //Checks message length
                                    else if (!newMessage.checkMessageLength()) {

                                        System.out.println("Message exceeds 250 characters.");
                                    }
                               
                                    else {
                                        //This will ask the user what to do with the message they sent
                                        System.out.println("Choose what to do with message sent: ");

                                        System.out.println("1.Send Message");
                                        System.out.println("2.Store Message");
                                        System.out.println("3.Disregard Message");

                                        System.out.print("Enter option: ");
                                        intmessageOption = scanner.nextInt();
                                        scanner.nextLine();

                                        //Send Message
                                        if(messageOption == 1) {

                                           sentMessages[sentCount] = newMessage.getMessage();
                                           recipients[sentCount] = newMessage.getRecipient();
                                           messageIDs[sentCount] = newMessage.getMessageID();
                                           messageHashes[sentcount] =newMessages.getMessageHash();

                                           sentCount++;

                                            
                                           System.out.println("Message successfully sent.");
                                        
                                        } 
                                        
                                        else if(messageOption == 2) {

                                           storedMesssages[storedCount] = newMessage.getMessage();

                                            System.out.println("Message successfully stored.");

                                           storedCount++;
                                            
                                        } 
                                        //Disregards messages
                                        else if(messageOption == 3) {
                                           disregardedMessages[disregardedCount] = newMessage.getMessage();

                                           disregardedCount++;

                                            System.out.println("Message disregarded.");
                                            
                                        } 
                                        
                                        else {
                                            System.out.println("Invalid message option."); //if message option is not on the menu, it will display this
                                        }
                                    } 
                                }
                                else if (choice == 2) {

                                    //if zero messages have been sent, it will show user that no messages were entered
                                    if(sentCount == 0) {

                                        System.out.println("No messages have been sent.");

                                    } else {
                                        System.out.println("==== SENT MESSAGES ====");

                                        for (int i = 0; i <sentCount; i++) {

                                            //i acts as a temp where the number of messages will be stored temporarily until user decides to view their sent messages
                                            System.out.println("Message ID: " + messageIDs[i]);
                                            System.out.println("Message Hash: " + messageHashes[i]);
                                            System.out.println("Recipient: " + recipients[i]);
                                            System.out.println("Message: " + sentMessages[i]);

                                            System.out.println("-------------------------------------");
                                        }
                                    }
                                }  
                                    //option 4 the menu for Stored messages
                                            else if(option == 4) {

                                                int storedOption;

                                                System.out.println("====== STORED MESSAGES =====");

                                                System.out.println("1.Display stored messages");
                                                System.out.println("2.Display longest message");
                                                System.out.println("3.Search by Message ID");
                                                System.out.println("4.Search by Recipient");
                                                System.out.println("5.Delete by message Hash");
                                                System.out.println("6.Display Report");

                                                storedOption = scanner.nextInt();
                                                scanner.nextLine();

                                                //Shows stored messages
                                                if(storedOption == 1) {

                                                    if(storedCount == 0) {
                                                        System.out.println("No stored messages.");

                                                    } else {
                                                        for (int i = 0; i <storedCount; i++) {

                                                            System.out.println("Message: " + storedMessages[i]);
                                                        }
                                                    }
                                                
                                              //Displays the longest Message
                                                if (storedOption == 2) {

                                                    //if there are zero long messages, it will display "No messages available"
                                                    if(sentCount == 0) {

                                                        System.out.println("No messages available.");

                                                    } else {
                                                        //longest messages will be stored temporarily only if the user sent long messages.
                                                        String longest = sentMessages[0];

                                                        for (int i = 1; i <sentCount; i++) {

                                                            if (sentMessages[i].length() > longest.length()) {

                                                                longest = sentMessages[i];
                                                            }
                                                        }
                                                        System.out.println("Longest message: " + longest);
                                                    }
                                                }
                                            
                                                else if(storedOptions == 3){

                                                System.out.print("Enter Message ID: ");

                                                String searchID = scanner.nextLine();

                                                boolean found = false;

                                                for (int i = 0; i <sentCount; i++) {

                                                    if (messageIDs[i].equals(searchID)) {

                                                        System.out.println("Recipient: " + recipients[i]);

                                                        System.out.println("Message: " + sentMessages[i]);

                                                        found = true;
                                                    }
                                                }
                                                if (!found) {
                                                    System.out.println("Message not found.");
                                                }
                                            } 

                                           //Search for recipiient
                                            else if (storedOption == 4) {
                                                
                                                System.out.print("Enter recipient number: ");

                                                String searchRecipient = scanner.nextLine();

                                                boolean found = false;

                                                //for loop will search for recipient by the number of searched recipients
                                                for (int i = 0; i <sentCount; i++) {

                                                    if (recipients[i].equals(searchRecipient)) {

                                                        System.out.println("Message: " + sentMessages[i]);

                                                        found = true;
                                                    }
                                                }
                                                if(!found){
                                            System.out.println("No messages found from this recipient.");
                                            }
                                            }
                                            
                                         //Deletes messages using Message Hash
                                            else if(storedOption == 5){
                        
                        System.out.println("Enter Message Hash: ");
                        
                        String searchHash = scanner.nextLine();
                        
                        boolean deleted = false;
                        
                   for(int i = 0; i <sentCount; i++){
                        
                        if(messageHashes[i].equals(searchHash)){
                        
                        sentMessages[i] = null;
                        messageIDs[i] = null;
                        messageHashes[i] = null;
                        recipients[i] = null;
                    
                    deleted = true;
                        
                        System.out.println("Message successfully deleted.");  
                         break;
                 }
               }
               //if messages are deleted, no message hash is found
                 if(!deleted){
                        System.out.println("Message hash not found.");
                        }       
                      } 
                                            
                         //Displays complete message report                   
                      else if(storedOption == 6){
                        System.out.println("==== MESSAGE REPORT ====");
                        
                    for(int i = 0; i <sentCount; i++){
                       
                        if(sentMessages[i] != null){ 
                        
                        System.out.println("Message ID: " + messageIDs[i]);
                        System.out.println("Message Hash: "+ messageHashes[i]);
                        System.out.println("Recipient: " + recipients[i]);
                        System.out.println("Message: " + sentMessages[i]);
                        
                        System.out.println("---------------------------------");
                        }
                    }    
                }
                                                }
                                            
                //Quit program
                else if(choice == 3){
                    
                        System.out.println("Thank you for using QuickChat!");
                        }
                
                //If user selects invalid option, it will loop and ask them to enter the options again
                        else{
                        System.out.println("Invalid option. Please Try Again!");
                        }
                                    }
                                }
                                                       if(storedOption == 5) {

                                                System.out.println("Enter Message Hash: ");

                                                String searchHash = scanner.nextLine();

                                                boolean deleted = false;

                                                for (int i = 0; i <sentCount; i++) {

                                                    if (messageHashes[i].equals(searchHash)) {

                                                        sentMessages[i] = null;
                                                        messageIDs[i] = null;
                                                        messageHashes[i] = null;
                                                        recipients[i] = null;

                                                        deleted = true;

                                                        System.out.println("Message successfully deleted.");
                                                        break;
                                                    }
                                                }
                                                //if messages are deleted, no message hash is found
                                                if (!deleted) {
                                                    System.out.println("Message hash not found.");
                                                }
                                                }
                                                       
                                             else if (storedOption == 6){
                                                System.out.println("==== MESSAGE REPORT ====");

                                                for (int i = 0; i <sentCount; i++) {

                                                    if (sentMessages[i] != null) {

                                                        System.out.println("Message ID: " + messageIDs[i]);
                                                        System.out.println("Message Hash: " + messageHashes[i]);
                                                        System.out.println("Recipient: " + recipients[i]);
                                                        System.out.println("Message: " + sentMessages[i]);

                                                        System.out.println("---------------------------------");
                                                        
                                                    }
                                                }
                                            }
                                        }
                                   //Quit
                                else if (choice == 3) {

                                    System.out.println("Thank you for using QuickChat!");
                                } 
                                
                                    //If user selects invalid option, it will loop and ask them to enter the options again
                    else {
                                    System.out.println("Invalid option. Please Try Again!");
                       }
                    }  
                    }


                scanner.close();    
                    }
                    }
                }
                }




        


        