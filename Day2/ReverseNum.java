import java.util.*;
public class ReverseNum {
    // static int getReverse(int n){
        
    //     int rev=0,temp=n;
    //     do{
    //         if(temp<10){
    //             rev=(rev*10)+temp;
    //             temp=0;
    //         }
    //         else{
    //             if(temp%10 ==0){
    //                 rev=rev*10;
    //             }else{
    //             rev=(rev*10)+(temp%10);
    //             }
    //              temp=temp/10;
    //         }

    //     }while(temp!=0);
    //     return rev;

    // }
    static int getReverse(int n){
        String str=Integer.toString(n);
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        return Integer.parseInt(rev);
        }

    
    public static void main(String[] args){
        Scanner ip=new Scanner(System.in);

        System.out.println("Enter the number to reverse :");
        int k=ip.nextInt();
        int reverse=getReverse(k);
        System.out.println("Reversed number is  : " + reverse);


    }
    
}
