import java.util.Scanner;


public class size{
    public static void main(String[] args ){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = sc.nextLine();
        int size = name.length();


        char first = name.charAt(0);
        char last = name.charAt(size-1);
        System.out.printf("Name : %s \n ",name);
        System.out.printf("Size of Name : %d \n",size);
        System.out.printf("Fisrt letter : %c \n ",first);
        System.out.printf("Last letter : %c \n ",last);

        sc.close();
    }
}