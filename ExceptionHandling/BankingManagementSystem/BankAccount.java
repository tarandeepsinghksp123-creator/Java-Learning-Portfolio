package ExceptionHandling.BankingManagementSystem;

public class BankAccount {
 
        private int balance = 10000 ;

    void deposit(int depositamount) throws InvalidAmountException {
        if (depositamount <= 0) {
            throw new InvalidAmountException(" Deposit amount is invalid");
        }
        balance += depositamount ;

    }
    void withdraw (int withdrawamount) throws InsufficientBalanceException,InvalidAmountException {
        if (withdrawamount <= 0){
            throw new InvalidAmountException ("Wihtdrawl amount must be positive");
        }
        if (withdrawamount > balance){
            throw new InsufficientBalanceException("Withdrawl amount must be less than balance");
        }
        balance -= withdrawamount ;
    }
    int getBalance (){
        return balance ;
    }

}
