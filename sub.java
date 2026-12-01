import java.util.Scanner;

public class sub{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String email;
        String user;
        String domain;
        while(true){
            System.out.print("Enter your Email : ");
            email = sc.nextLine();            
            if(email.indexOf("@") == -1 || email.indexOf("@") == email.length() -1 || email.indexOf("@") == 0 || email.indexOf(".") == -1 || email.indexOf(" ") != -1){
                System.out.println("Plz Enter the Valid Email Address!!");}
            else{break;}
        }

        user = email.substring(0, email.indexOf("@"));
        domain = email.substring(email.indexOf("@") + 1);
        System.out.println("Your Email is : " + email);
        System.out.println("User Name : " + user);
        System.out.println("Domain : " + domain);
        
        sc.close(); 
        
    }
}