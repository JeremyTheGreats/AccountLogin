
package login;

import java.util.Scanner;


public class Login {

    
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
    
    while(true){
        
        System.out.println("Welcome to J-Tech");
        
        System.out.println(" [1] Log in");
        System.out.println(" [2] Register");
        System.out.println(" [3] Exit");
        System.out.print("\nEnter you choice : ");
        int res = in.nextInt();
        
            if ( res == 1 ) {
                
                Sign_in.Signin();
            }
            else if ( res == 2 ) {
                
                Register.Register();
            }
            else if ( res == 3 ) {
                
                System.out.println("Thank you for Using!");
                break;
            }
            else {
                
                System.out.println("Invalid Input. Try Again!");
            }
            
    }
    }
}
