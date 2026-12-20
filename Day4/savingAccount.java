package Day4;

public class savingAccount extends bankAccount{
    public savingAccount(int accountNumber, String accountHolderName) {
        super(accountNumber, accountHolderName);
        //TODO Auto-generated constructor stub
    }

    public savingAccount(int accountNumber, String accountHolderName, double balance){
        super(accountNumber, accountHolderName, balance);

    }
    @Override
    void  withdraw(double amt){
    if(amt<getBalance()){
        super.withdraw(amt);
        System.out.println("Withdrawal successful. Balance is : " + getBalance());
    }
    else{
        System.out.println("Insufficient funds.");
    }
    
    }
}
