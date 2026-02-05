package simplelogin;

import java.util.Scanner;

public class SimpleLogin {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String realUsername = "admin";
        String realPassword = "1234";
        
        int count = 0;
        boolean gotIn = false;
        
        System.out.println("LOGIN SYSTEM");
        
        while (count < 3 && gotIn == false) {
            
            System.out.println("\nTry number " + (count + 1));
            
            System.out.print("Type username: ");
            String usernameTry = scanner.nextLine();
            
            System.out.print("Type password: ");
            String passwordTry = scanner.nextLine();
            
            System.out.println("Password was: " + hidePassword(passwordTry));
            
            if (usernameTry.equals(realUsername) && passwordTry.equals(realPassword)) {
                System.out.println("Good! You are in!");
                gotIn = true;
            } else {
                System.out.println("Wrong!");
                count = count + 1;
            }
        }
        
        if (gotIn == false) {
            System.out.println("Too many wrong tries. Bye!");
        }
        
        scanner.close();
    }
    
    public static String hidePassword(String pass) {
        String stars = "";
        for (int i = 0; i < pass.length(); i++) {
            stars = stars + "*";
        }
        return stars;
    }
}
