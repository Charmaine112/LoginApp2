/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package login.app;
 
/**
 *
 * @author Student
 */
public class LoginApp {
 String username;
    String password;
    String cellNumber;

    boolean CheckUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            return true;
        } else {
            System.out.println("Username is not correctly formatted;please ensure that"
                    + "your username contains an underscore and is no more than five"
                    + "characters in lenth");
            return false;

        }
  
         }

    boolean CheckPassword(String password) {
        boolean longenough = password.length() >= 8;
        boolean hasCapital = password.matches(".[A-Z].");
        boolean hasNumber = password.matches(".[0-9].");
        boolean hasSpecial = password.matches(".[!@#$%^&(),.?\"] ");
        if (longenough && hasCapital && hasNumber && hasSpecial) {
            return true;
        } else {

            System.out.println("Password is not correctly formatted;please ensure that"
                    + "the password contains at least eight characters,a capital letter"
                    + "a number and a special character");
            return false;

        }

    }
    
     boolean CheckCellNumber(String number) {
        boolean matches = number.matches("^//+//d{1,3}//d{1,10}$");
        if (matches) {
            return true;
        } else {
            System.out.println("Cell phone number incorrectlg formatted or"
                    + "does not contain internationsl code");
            return false;
        }

    }
     
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getcellphonenumber() {
        return cellNumber;
    }
}

    public class Login {
     String username;
     String password;
     String firstName;
     String lastName;
     
     public Login(String username, String password, String firstname, String lastname) {
     this.username = username;
     this. password = password;
     this.firstName = firstname;
     this.lastName = lastname;
     
     }
    
    public String loginUser(String enteredUser, String enteredPass) {
        if(enteredUser.equals(username)&& enteredPass.equals(password)){
            return "Welcome" + firstName +"" +lastName+"it is great to see you again.";
            
        }
        return "Username or password incorrect,please try again.";
    }
    }
    
     

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
