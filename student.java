import java.util.Scanner;


public class student{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String name;
        int age;
        int s1,s2,s3,total = 0;
        double avg = 0;

        System.out.print("Enter your Name : ");        
        name = sc.nextLine();

        System.out.print("Enter you age : ");
        age = sc.nextInt();


        while(true){
        System.out.print("Enter the the First Subject marks : ");
        s1 = sc.nextInt();
        if (s1 >100 || s1 <0){
            System.out.println("Plz enter marks( between 0 - 100)");
            }
        else{break;}
        }

        
        while(true){
        System.out.print("Enter the the Second Subject marks : ");
        s2 = sc.nextInt();
        if (s2 >100 || s2 <0){
            System.out.println("Plz enter marks( between 0 - 100)");
            }
        else{break;}
        }
    

        
        while(true){
        System.out.print("Enter the the Third Subject marks : ");
        s3 = sc.nextInt();
        if (s3 >100 || s3 <0){
            System.out.println("Plz enter marks( between 0 - 100)");
            }
        else{break;}
        }
        

        total = s1+s2+s3;
        avg = total/3.0;
        System.out.println("Name : "+name);
        System.out.println("Age :"+age);  
        System.out.println("Subject-1 Marks :"+s1); 
        System.out.println("Subject-2 Marks :"+s2);
        System.out.println("Subject-3 Marks :"+s3);
        System.out.println("Total Marks :"+total);
        System.out.println("Average Marks :"+avg);
        System.out.println((avg>=35) ? "Result : Pass" : "Result : Fail");




        sc.close();
    }
}