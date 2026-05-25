/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121.prog5121poe;

/**
 *
 * @author Student
 */

 import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class Message{
    
  private String messageID;
  private String Recipient;
  private String message;
  private String messageHash;
  private int numMessagesSent;
 
  
  // Storing messages that have been sent
  private static ArrayList<String> sentMessages = new ArrayList<>();
  
  //Constructor
  
  public Message(int numMessageSent,String Recipient,String message){
    this.numMessagesSent = numMessagesSent;
    this.Recipient = Recipient;
    this.message = message;
    this.messageID = formMessageID();
    this.messageHash = createMessageHash();
  }
  
  // Generate random 10 digit meesageID
  private String formMessageID(){
  Random random = new Random();
  long number = 1000000000L + (long)(random.nextDouble()*900000000L);
  return String.valueOf(number);
  }

// check recipient ID length
 public boolean checkMessageID(){
  return messageID.length()<= 10;
 }
  //Checking the cellphone numbers of the recipient
 public String checkRecipientCell(){
  if (Recipient.startsWith("+27") && Recipient.length()<=8){
    return "Cellphone number is captured successfully.";
  }else
   {
   return "cellphone number in no correctly formatted it must contain "
           + "the internal code(+27) and must be less than 10 characters long ";
  }
 }
 //Creating message Hash
 
public String createMessageHash(){
  
  String[] words = message.split(" ");
  
  String firstWord = words[0].toUpperCase();
  String lastWord = words[words.length - 1].toUpperCase();
  
  return messageID.substring(0, 2) + ":" + numMessagesSent + ":" + firstWord + lastWord;
}

//Options of sending messages
public String sentMessage(){
    Scanner input = new Scanner (System.in);
    
 System.out.printf("\n choose an option\n");
 System.out.printf("1. Send Message\n");
 System.out.printf("2.Disregard message\n");
 System.out.printf("3.Store message\n");
 
 int choice = input.nextInt();
 input.nextLine();
 
 switch(choice){
     case 1:
         sentMessages.add(message);
         return "message successfully sent.";
                 
     case 2:
         return "press 0 to delete message.";
         
     case 3:
     default :
     return "Message successfully stored.";  
  }
 }
  
 // Printing all the messages that have been sent
public static String printMessages(){
    if(sentMessages.isEmpty()){
      return "There is no message sent.";
    }
    StringBuilder result =  new StringBuilder();
    for(String msg : sentMessages){
     result.append(msg).append("\n");
    }
    return result.toString();
}
@SuppressWarnings("unchecked")
public String storeMessage() {
    JSONObject messageDetails = new JSONObject();
    messageDetails.put("messageID", messageID);
    messageDetails.put("recipient", Recipient);
    messageDetails.put("message", message);
    messageDetails.put("messageHash", messageHash);
    messageDetails.put("numMessagesSent", numMessagesSent);

    JSONArray messageList = new JSONArray();
    messageList.add(messageDetails);

    try (FileWriter file = new FileWriter("storedMessages.json", true)) {
        file.write(messageList.toJSONString());
        file.write(System.lineSeparator());
        file.flush();
        return "Message successfully stored.";
    } catch (IOException e) {
        return "Error storing message: " + e.getMessage();
    }
}


// Returning the total number of messages that were sent
public static int returnTotalMessages(){
   return sentMessages.size();
}
//Getter
public String getMessageID(){
    return messageID;
}
public String getMessageHash(){
    return messageHash;
}
}

    

