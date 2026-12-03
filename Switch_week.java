import java.util.Scanner;
public class Switch_week{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String week;
        System.out.println("-----------WEEK CHECKING ----------");
        System.out.print("Enter the Week name to check the working days : ");
        week = sc.nextLine().toLowerCase();
        
        switch(week){
            case "sunday","saturday" -> System.out.println("The Day is Holiday");
            case "monday","tuesday","wednesday","thursday","friday"-> System.out.println("Working Day !!");
            default  -> System.out.println("Invalid Day !!");
        }





        sc.close();
    }
}