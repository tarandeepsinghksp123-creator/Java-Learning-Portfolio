package ExceptionHandling;
import java.util.*;
class InsufficientbalanceException extends Exception {
    InsufficientbalanceException (String message) {
        super(message);
    }
}

class BankAcc {
    int balance = 10000 ;
    void withdraw (int amount) throws InsufficientbalanceException {
        if (amount > balance) {
            throw new InsufficientbalanceException ("withdrawl ammount is invalid");
        }
        else {
            balance = balance - amount ;
            System.out.println("The updated balance is :" +balance);
        }
    }
}
public class CustomException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAcc account = new BankAcc();
        
        System.out.println("The balance is :" +account.balance);
        System.out.println("Enter withdrawl amount");
        int amount = sc.nextInt();

        try {
            account.withdraw(amount);

        }catch (InsufficientbalanceException e) {
            System.out.println(e.getMessage());

        }
        
    }
}


    

