package Day1;

public class test2{
    
String instnace_str_name="krushna";
public static String static_str_name; 
public static void main(String[] args){
        test2 obj1=new test2();
        test2 obj2=new test2();
        obj1.instnace_str_name="sarang";




        System.out.println(obj2.instnace_str_name);
        System.out.println(obj1.instnace_str_name);
        System.out.println(static_str_name);


    }
}
