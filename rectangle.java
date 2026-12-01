import java.util.Scanner;

public class rectangle{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double side1 = 0;
        double side2 = 0;
        double area = 0;
        System.out.print("Enter the side 1 :");
        side1 = sc.nextInt();
        System.out.print("Enter the side 2 :");
        side2 = sc.nextInt();
        area = side1 * side2;
        System.out.println("Side 2 :"+side2+"Cm");    
        System.out.println("Side 1 :"+side1+"Cm");    
        System.out.println("Area is : "+ area+" Cm²");
        


        sc.close();
    }
}