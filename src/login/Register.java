
package login;

import config.config;
import java.util.Scanner;

public class Register {
    
    public static void Register() {
        
        Scanner in = new Scanner(System.in);
        
        String type = null;
        
        System.out.print("Enter your Name : ");
        String name = in.next();
        
        System.out.print("Enter your Username : ");
        String user = in.next();
        
        System.out.print("Enter your Password : ");
        String pass = in.next();
        
        System.out.print("Enter your Email : ");
        String email = in.next();
        
    while (true){
            
        System.out.print("Enter your Type ( 1 = Admin / 2 = Staff / 3 = Manager ) : ");
        int res = in.nextInt();
             
            if ( res == 1 ){
                
                type = "Admin";
                break;
            }
            else if ( res == 2 ){
                
                type = "Staff";
                break;
            }
            else if ( res == 3 ){
                
                type = "Manager";
                break;
            }
            else {
                System.out.println("\nError: Invalid!");
            
            }
            
    }        
        config con = new config();
        
        String sql = "INSERT INTO table_accounts ( name, user, password, email, type, status ) VALUES ( ?, ?, ?, ?, ?, ? )";
        
        con.addRecord(sql, name, user, pass, email, type, "Pending");
    
        
    }
}
