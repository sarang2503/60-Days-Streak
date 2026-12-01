import java.util.*;
public class AreaOfSqCi {
    public static void getarea(int a ){
        System.out.println("Area of square is : " + (a*a));
    }
    public static void getarea(int l, int b){
        System.out.println("Area of rectangle is : " + (l*b));
    }
    public static void main(String[] args){
        Scanner ip=new Scanner(System.in);
        int option=0;
        do{
            System.out.println("Choose opertion : /n 1. Area of Square /n 2. Area of rectangle /n 3. Exit");
            option=ip.nextInt();
            switch(option){
                case 1 : 
                    System.out.println("Enter the lengh of square :");
                    getarea(ip.nextInt());
                    break;
                case 2 :
                    System.out.println("Enter the length and width of rectangle : ");
                    getarea(ip.nextInt(), ip.nextInt());
                    break;
                case 3 :
                    System.out.println("Exiting the program");
                    break;
            }


        }while(option!=3);

    }
    
}
