import java.util.*;
public class Factorial {
    static int fact(int n){

        return ((n== 0 || n==1)? 1: n* fact(n-1));

    }
    public static void main(String[] args){
        Scanner ip=new Scanner(System.in);
        

        System.out.println("Enter the number to calculate the factorial: ");
        int a=ip.nextInt();
        System.out.println("The Factorial of " +a + "is : " + fact(a));


    }
}
