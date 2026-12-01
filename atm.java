    import java.util.Scanner;
    public class atm{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("1. Chech Balance");
            System.out.println("2. Deposite");
            System.out.println("3. WithDraw");
            System.out.println("4. Exit");
            double bank = 1000.0; // default 1000;
            int user = 0 ;            
            while(true){
                System.out.print("Enter your option : ");
                user = sc.nextInt();
                if(user<=0 || user >5){
                    System.out.println("Plz Enter option(1 to 4)!");
                }
                else{break;}
            }
            if(user == 1){
                System.out.printf("Current Bank Balance : $ %.2f \n",bank);
            }
            else if (user == 2){
                double temp_dep = 0;
                while(true){
                    System.out.print("Enter the ammount to Depostite : $");
                    temp_dep = sc.nextDouble();
                    if(temp_dep <=0 || temp_dep > 9999999){
                        System.out.println("Plz Enter valid ammount!!");}
                    else{
                        break;}
                    }
                bank+= temp_dep;
                System.out.printf("Current Bank Balance : $ %.2f \n",bank);
            }
            else if (user == 3){
                double temp_with = 0;
                System.out.printf("Current Bank Balance : $ %.2f \n",bank);
                while(true){
                    System.out.print("Enter the Ammount to With draw : ");
                    temp_with = sc.nextDouble();
                    if(temp_with <=0 || temp_with > bank){System.out.println("Plz Enter Vallid Ammount !!!");}
                    else{ break;}
                }
                bank-= temp_with;
                System.out.printf("Current Bank Balance : $ %.2f \n",bank);
            }
            else{
                System.out.println("Exit");
            }
            sc.close();
        }
    }