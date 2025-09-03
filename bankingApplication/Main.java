package bankingApplication;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<CreateAcc>accounts=new ArrayList<>();
        while(true){
            System.out.println("simple banking system");
            System.out.println("1. Create Account");
            System.out.println("2.  deposit");
            System.out.println("3.  withdraw");
            System.out.println("4. check balance");
            System.out.println("5. exit");
            int choice=input.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Please enter the account  name");
                    String name=input.next();
                    System.out.println("enter initial balance");
                    double balance=input.nextDouble();
//                    System.out.println("enter acc number");
//                    int number=input.nextInt();

                    CreateAcc acc =new CreateAcc( name,balance);
                    accounts.add(acc);
                    System.out.println("Account created successfully");
                    break;
                    case 2:
                        System.out.println("Please enter the account number");
                       int number=input.nextInt();
                        for(CreateAcc a:accounts){
                            if(a.getAccnumber()==number){
                                System.out.println("Enter amount");
                                double amount=input.nextDouble();
                                a.deposit(amount);
                                System.out.println("update balance:" +a.getaccbalance());

                            }

                        }
                        break;
                        case 3:
                            System.out.println("Please enter the account number");
                            number=input.nextInt();
                            for(CreateAcc a:accounts){
                                if(a.getAccnumber()==number){
                                    System.out.println("Enter amount");
                                    double amount=input.nextDouble();
                                    a.withdraw(amount);
                                    System.out.println("update balance:" +a.getaccbalance());
                                }
                            }
                            break;
                            case 4:
                                System.out.println("Please enter the account number");
                                number=input.nextInt();
                                for(CreateAcc a:accounts){
                                    if(a.getAccnumber()==number){
                                        System.out.println("Balance:"+a.getaccbalance());
                                    }
                                }
                                break;
                                case 5:
                                    System.out.println("exit");
                                    input.close();
                                    return;
            }

        }
    }
}
