
public class Employee{
    public static void main(String[] args){
        emp p1=new emp();
        p1.name="krushna";
        p1.age=22;
        p1.salary=10000; 
        p1.EmployeementStatus=true;   

        System.out.println("employee details are :");
        p1.getName();
        p1.getAge();
        p1.getSalary();
        p1.getEmployeementStatus();


    }
}
class emp{
   String name;
   int age;
   double salary;
   Boolean EmployeementStatus;

   void getSalary(){
    System.out.println("Salary is: "+salary);
   }
   void getName(){
    System.out.println("Name is: "+name);
   }
   void getAge(){
    System.out.println("Age is: "+age);
   }
    void getEmployeementStatus(){
        String sts=EmployeementStatus?"Active":"Inactive";
     System.out.println("Employeement Status is: "+sts);
    }

}