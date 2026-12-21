package Day4;

public class currentAccount extends bankAccount{
    currentAccount(int accountNumber, String accountHolderName, double balance){
        super(accountNumber, accountHolderName, balance);
    }
    currentAccount(int accountNumber, String accountHolderName){
        super(accountNumber, accountHolderName);
    }

    @Override
    void withdraw(double amt){
        if(amt<getBalance()){
            super.withdraw(amt);
            System.out.println("Withdrawal successful. Balance is : " + getBalance());
        }
        else if(amt-this.getBalance()<5000){
            super.withdraw(amt);
            System.out.println("Withdrawal successful. Balance is : " + getBalance());

        }
        else{

            System.out.println("Insufficient funds.");
        }
    }
}

