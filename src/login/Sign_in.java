package login;

import config.config;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Sign_in {
    
    public static void Signin(){
        
        Scanner in = new Scanner(System.in);
        config con = new config();
        
        System.out.print("Enter Username : ");
        String user = in.next();
        
        System.out.print("Enter Password : ");
        String pass = in.next();
        
        String sql = "SELECT * FROM table_accounts WHERE user = ? AND password = ?";
        
        List<Map<String, Object>> results = con.fetchRecords(sql, user, pass);
        
        if (!results.isEmpty()) {
            
            String username = results.get(0).get("user").toString();
            String type = results.get(0).get("type").toString().toLowerCase();
            String status = results.get(0).get("status").toString();
            
            if ( status.equals("approved") ){ 
                
                switch (type) {
                    
                    case "admin":
                        System.out.println("Login Successful! Welcome " + username + " (Admin)");
                        break;

                    case "staff":
                        System.out.println("Login Successful! Welcome " + username + " (Staff)");
                        break;

                    case "manager":
                        System.out.println("Login Successful! Welcome " + username + " (Manager)");
                        break;

                    default:
                        System.out.println("Unknown role: " + type);
                }
            }
            else{
                System.out.println("You need a Approval before you log in!");
            }
            
        } else {
            System.out.println("Invalid username or password.");
        }
            
    }
}
