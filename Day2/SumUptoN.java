import java.util.*;
public class SumUptoN {
    public static void main(String [] args){
        Scanner ip=new Scanner(System.in);

        System.out.println("Enter the number to calculate the sum upto N: ");
        int sum=0,a=ip.nextInt();
        if(a==0){
                System.out.println("Sum is zero");
        }
        else if (a<0){

            System.out.println("Please enter a positive number");
        }
        else{
            for( int i=1; i<=a;i++){
            sum+=i;
        }
        System.out.println("Sum is : " + sum);
        
        }
        


    } 
}
