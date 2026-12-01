import java.util.Scanner;

// Formul is wrong !!!!

public class intrest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double pammount =0;
        double time = 0;
        double rate =0;
        double ammount = 0;
        System.out.print("Enter the principle Ammount : ");
        pammount = sc.nextDouble();
        System.out.print("Enter the Time in years : ");
        time = sc.nextDouble();
        System.out.print("Enter Rate of intrest : ");
        rate = sc.nextDouble();
        ammount = pammount * Math.pow(1+ rate/ time , time );
        System.out.printf("Ammount : %.2f",ammount);



        sc.close();

    }
}