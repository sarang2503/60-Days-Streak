package Day4;

public abstract class bankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public bankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    public bankAccount(int accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0; // Default balance
    }
    void deposite(double amount){
        this.balance+=amount;
    }
    void checkbalance(){

        System.out.println("Balance is : " + balance);
    }
    void withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("Withdrawal successful. Balance is : " + balance);
        } else {
            System.out.println("Insufficient funds.");
        }
    }
    void displayAccountDetails(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
    void setName(String name){
        this.accountHolderName=name;
    }
    void setAccountNumber(int accountNumber){
        this.accountNumber=accountNumber;
    }
    void getName(){
        System.out.println("Account Holder Name: " + accountHolderName);
    }
    String getAccountHolderName(){
        return accountHolderName;
    }
    int getAccountNumber(){
        return accountNumber;
    }
    double getBalance(){
        return balance;
    }

}
