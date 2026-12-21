import java.util.*;
import java.lang.*;
public class Final {
      public static void main(String[] args){
        Scanner ip=new Scanner(System.in);
        List<Employee> emps=new ArrayList<>();
        int option=0;
        do{
            System.out.println("Choose option \n1: Add Employee\n2:Display All employees\n3:Update Employee Details\n4:Remove an employee\n5:Display totle number of employees\n6:exit");
            option=ip.nextInt();
            if(option==1){
               
                System.out.println("enter Name : ");
                String Name=ip.next();
                System.out.println("enter Department : ");
                String Dept=ip.next();
                 System.out.println("enter Salary : ");
                 String Salarystr=ip.next();
                Double Salary=Double.valueOf(Salarystr);
                Employee e=new Employee(Name,Dept,Salary);
                emps.add(e);

            }
            else if(option==2){
                for(Employee e:emps){
                    System.out.println("------------------------------------------------------------\nName : "+ e.getName());
                    System.out.println("EmployeeId : "+ e.getId());
                    System.out.println("Department : "+ e.getDept());
                    System.out.println("Salary : "+ e.getSalary());
                }

            }
            else if(option==3){

            }
            else if(option==4){

            }
            else if(option==5){

            }
            else if(option==6){

            }
            else{
                System.out.println("Choose correct option");
            }
        }while(option!=6);
    }
}
