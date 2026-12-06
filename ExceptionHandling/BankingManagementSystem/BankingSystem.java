package ExceptionHandling.BankingManagementSystem;
import java.util.*;

public class BankingSystem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        System.out.println("Initial balance : " +account.getBalance());

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the deposit amount ");
        int depositamount = sc.nextInt();
        try {
            account.deposit(depositamount);
            System.out.println("Deposit successful");
        }
        catch (InvalidAmountException e){
            System.out.println(e.getMessage());
        }
        

        System.out.println("Enter the withdrawl amount");
        int withdrawamount = sc.nextInt();

        try {
            account.withdraw(withdrawamount);
            System.out.println("Withdraw Succesfull ");
        }
        catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
        catch (InvalidAmountException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Current balance " +account.getBalance());
    
    }
    
}
