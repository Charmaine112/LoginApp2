/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login.app;
import java.until.Scanner;

/**
 *
 * @author Student
 */
public class MessageApp {
    String messageID;
    String recipient;
    String message;
    String messageHash;
    }
    // Generate a random 10-digit message ID
    public String generateMessageID() {
        Random rand = new Random();
        StringBuilder id = new StringBuilder();
        for (int i =0; i < 10; i++);
        id.append(rand.nextInt(10));
        return messageID;
        
    }
     // Check ID length
    public boolean checkMessageID() {
        return id != null && id.lenggth() ==10;
    }
    // check recipient formatting
    public String checkRecipientCell(String cell){
        if (cell.length() <=10 && cell.startsWith("+")){
            recipient = cell;
            return "Cell phone number successfully captured.";
        }else{
            return "Cell phone number is incorrectly formatted or"
                    + "does not contain an international code."
                    + "please correct the number and try again.";
        }
    }
    // check message length
    public String checkMessageLength(String msg) {
        if (msg.length() <= 250) {
            text = msg;
            return "Message ready to send.";
        } else{
            int difference = msg.length() - 250;
            return "Message exceeds 250 characters by" + difference +
                    "; please reduce the size.";
                }
    }
    // Creat message hash
    public String createMessageHash() {
        if (text == null || text.isEmpty()) {
            return "";
        }
    String fristTwo = id.substring(0,2);
    String[] words = text.split(" ");
    String firstword = words[0];
    String lastword = words[words.length-1];
        String firstTwo;
        String firstWord;
        String number;
    String hash = firstTwo + "_" + number + "/" + firstWord + "_" + lastword;
    return hash.toUpperCase();
    } 
     // Handle send / discard / store
    public String sendMessage(int option) {
        if (option ==1) {
            int totalMessagesSent = 0;
            totalMessagesSent++;
            String id = null;
            String text = null;
            String output = "Message ID:" + id + "/nMessage Hash: " +
              creatMessagehash() + "/nRecipient: " + recipient +
              "/nMessage: " + text;
            return "Message successfully sent.";
        }else if (option ==2) {
            return "press 0 to delete the message.";
        } else if (option ==3) {
            return "Message successfully stored.";
        }
          return"";          
        }
    public String printMessage() {
        StringBuilder all = new StringBuilder();
        Iterable<String> sentMessages = null;
        for (String s : sentMessages) {
            all.append(s).append("/n/n");
        }
        return all.toString();
    }
    public int returnTotalMessages() {
        return totalMessagesSent;
    }
    public void  returnTotalMessage(int num) {
        int number = num;
    }
    
public class MessageApp {
    public static void main(String[] args) {
        Message message = new Message();
        Scanner scanner = new Scanner(System.in);
        int messageNumber = 1;
        
        while(true){ 
            System.out.println("1. send Message");
            System.out.println("2. show recently sent message");
            System.out.println("3. Quit");
            System.out.println("Choose an option: ");
            int option = scanner.nextInt();
            Scanner.nextLine(); // consume newline
            
            switch (option) {
                case 1:
                    sendMessage(message, Scanner, messageNumber);
                    messageNumber++;
                    break;
                case 2;
                System.out.println(message.printlnMessage());
                break;
                case 3:
                    System.out.println("Googbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
    }
}
 public static void sendMessage(Message message, Scanner scanner, int messageNumber){
     message.sentMessageNumber(messageNumber);
     message.generateMessageID();
     
     System.out.println("Enter receipient number: ");
     String recipient = scanner.nextLine();
     
     System.out.println(Message.checkRecipientCell(recipient));
     
     System.out.print("Enter recipient number: ");
     String msg = Scanner.nextLine();
     
     System.out.println(message.checkRecipientCell(recipient));
     
     System.out.print("Enter message: ");
     String recipient = scanner.nextLine();
     
     System.out.println(message.checkMessageLength(msg));
     
     System.out.println("1. send Message");
     System.out.println("2. Disregard Message");
     System.out.println("3. store Message to send later");
     System.out.println("Choose an option: ");
     int option = scanner.nexttInt();
     scanner.nextLine(); // consume newline
     
     System.out.println(message.sendMessage(option));
 }



    
            
            
            
            
      



        
    

