import java.util.Scanner;
import java.util.regex.*;
 
public class ACT6RegEx {
    static Scanner sc = new Scanner (System.in);
    static Pattern pattern;
    public static void main (String[] args) {
        String regEx = "[A-Za-z0-9._]+@[A-Za-z]+\\.(com|net$)";
        boolean isInputting = true;
        while(isInputting) {
            System.out.print("Enter email: ");
            String email = sc.nextLine();
 
            if (email.equalsIgnoreCase("exit")) {
                isInputting = false;
                break;
            }
            boolean e_mail = Pattern.matches(regEx, email.trim());
            if (e_mail) {
                System.out.print("Valid email. ");
                getusername(email);
            } else {
                System.out.print("Invalid email format!\n");
            }
        }
    }
    static void getusername(String email) {
        String domainRegex = "@[A-Za-z]+\\.(com|net$)";
        String username = email.replaceAll(domainRegex, "");
        System.out.printf("Username: %s\n", username);
    }
}