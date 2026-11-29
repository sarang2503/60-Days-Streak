import java.util.Scanner;

public class Calculator {

    public static void main(String[] args){

        Scanner ip=new Scanner(System.in);
        int a,b;
        System.out.println("Enter a : ");
        a=ip.nextInt();
        System.out.println("Enter b : ");
        b=ip.nextInt();
        System.out.println("Sum is : "+(a+b));

        ip.close();
    }
    
}
