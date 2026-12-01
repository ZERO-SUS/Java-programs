import java.util.Scanner;

public class condition{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter your name : ");
        String name = sc.nextLine();
        System.out.print("Enter you age : ");
        int age = sc.nextInt();
        System.out.printf("Welcom %s . Goog Morning \n",name);

        if(age>=18){
            System.out.println("You are eligible for DL ");
        }
        else if ( age<18 && age >0){
            System.out.println("You are not eligible for DL ");
        }
        else{
            System.out.println("Invalid age value !!");
        }






        sc.close();
    }
}