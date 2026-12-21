package Day4;

public class bankingService {
    public static void main(String[] args){
        bankAccount[] account=new bankAccount[10];

        account[0]=new savingAccount(10, "John", 1000);
        account[1]=new currentAccount(20, "Alice", 2000);





        
    }
    int searchAccount(bankAccount[] account,int accountNumber){
        for(int i=0;i<10;i++){
            if(account[i].getAccountNumber()==accountNumber){
                return i;
            }
        }
        return -1; // Account not found
    }
    int searchAccount(bankAccount[] account, String accountHolderName){
        for(int i=0;i<10;i++){
            if(account[i].getAccountHolderName().equals(accountHolderName)){
                return i;
            }
        }
        return -1; // Account not found
    }
    int transferMoney(bankAccount[] account, int fromAccountNumber, int toAccountNumber, double amount){
        
        int fromIndex=searchAccount(account, fromAccountNumber);
        int toIndex=searchAccount(account, toAccountNumber);

        if(fromIndex==-1 || toIndex==-1){
            System.out.println("One or both accounts not found.");
            return -1;
        }

        if(account[fromIndex].getBalance()<amount){
            System.out.println("Insufficient funds in the source account.");
            return -1;
        }

        account[fromIndex].withdraw(amount);
        account[toIndex].deposite(amount);
        System.out.println("Transfer successful. New balance of source account: " + account[fromIndex].getBalance());
        System.out.println("New balance of destination account: " + account[toIndex].getBalance());
        return 0;
    }

}
