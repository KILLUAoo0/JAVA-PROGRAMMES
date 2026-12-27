import java.util.Scanner;


public class AtmMachine{
    public static void main(String[] args) {
        // VARIABLES
        Scanner sc= new Scanner(System.in);
        int balance= 100;
        int option;
        int amount;
        
        //MENU 
        System.out.println("This is an atm machine");
        do{
            System.out.println("1.Withdraw money\n 2.Deposit money\n 3.View balance\n 4.exit");
            option= sc.nextInt();
            switch(option){
                case 1:
                    System.out.println("Enter withdrawl amount");
                    amount= sc.nextInt();
                    if(amount>balance){
                        System.out.println("Not enough balance");
                    }else{
                        balance -= amount;
                    }
                    System.out.println("Total balance: "+ balance);
                    break;
                case 2:
                    System.out.println("Enter deposit amount");
                    amount= sc.nextInt();
                    balance += amount;
                    System.out.println("Total balance: "+ balance);
                    break;
                case 3:
                    System.out.println("Your bank balance is: " + balance); 
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid option \n Try again");
                    break;          
            }
            System.out.println("");
            
        }while (option != 4);
        sc.close();
    }
}