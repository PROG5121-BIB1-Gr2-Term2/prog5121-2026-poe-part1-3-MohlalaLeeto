/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121.prog5121poe;

/**
 *
 * @author Student
 */
public class LOGINCLASS {
    
      // Declare variables
     String userName = "";
     String password = "";
     String cellPhoneNumber ="";
     String firstName = "";
     String lastName = "";
    
    //Method for checking userName condition
    boolean checkUserName(String userName){
       //condition to check username
       if(userName.length()<= 5 && userName.contains("_")){
           return true;
       }
       else{
           return false;
       }
    }
    
    //Method for checking password complexity
    boolean checkPasswordComplexity(String password){
        
      // CORRECT - checks if password CONTAINS at least one of each
boolean capitalLetter    = password.matches(".*[A-Z].*");
boolean hasNumber        = password.matches(".*[0-9].*");
boolean specialCharacter = password.matches(".*[!@#$%^~*&?><].*");
boolean lengthIs         = password.length() >= 8;
        
        if (lengthIs && specialCharacter && hasNumber && capitalLetter) {
            return true;
        } else {
            return false;
        }
        
    }
    
     //Method for checking cell phone number condition 
     boolean checkCellPhoneNumber(String cellPhoneNumber) {

    if (cellPhoneNumber.matches("\\+27[0-9]{9}")) {
        return true;
    } else {
        return false;
    }
}
      
    //Method for register user
     String registerUser(){
        
        if (!checkUserName(userName)) {
            return "Username is not correctly formatted; please ensure that your username "
                 + "has an underscore and is no more than five characters in length.";
        }
 
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that your password "
                 + "consists of at least 8 characters, a capital letter, a number, and a special character.";
        }
 
        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
 
        
        return "Registration successful";
    }
    
     
     //Method for logging in user
    // Method for logging in user
    boolean loginUser(String loginUserName, String loginPassword) {
    
    if (userName.equals(loginUserName) && password.equals(loginPassword)) {
        return true;
    } else {
        return false;
    }
}
        //Method for checking login status 
     String loginStatus(boolean loginSuccessful, String firstName, String lastName) {
        
        if (loginSuccessful) {
            System.out.println("Welcome " + firstName + " " + lastName + ", it is great to see you again.");
            return "Login successful";
        } else {
            System.out.println("Login failed.");
            return "Login failed";
        }
    }
    
    
}

    
