package Day4;

public class savingAccount extends bankAccount{
    private float intrestRate;
    
    public savingAccount(int accountNumber, String accountHolderName) {
        super(accountNumber, accountHolderName);
        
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
    void setIntrestRate(float interestRate){
        this.intrestRate=interestRate;
    }
float intrestRate(){
    return intrestRate;
}
void getIntrestAmount(){
    double interestAmount=getBalance()*intrestRate/100;
    System.out.println("Interest Amount is : "+interestAmount);




}
}
