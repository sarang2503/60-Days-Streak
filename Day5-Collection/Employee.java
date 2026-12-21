import java.util.*;
public class Employee extends varss {
    private int empId;
    private String empName;
    private String dept;
    private double salary;

    public Employee(String Name, String dept, Double salary){
        super();
        this.empId=this.getEmployeeId();
        this.empName=Name;
        this.dept=dept;
        this.salary=salary;
    }
    public Employee(){

        super();
        this.empId=this.getEmployeeId();
        this.empName="";
        this.dept="";
        this.salary=-1;
    }

    public String getDept() {
        return dept;
    }
    public int getId(){
        return empId;

    }
    public double getSalary(){
        return salary;
    }
    public String getName(){
        return empName;
    }
    public void setName(String name){
        this.empName=name;  
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
    public void setId(int id){
        this. empId=id;
    }
    public void setDept(String Dept){
        this.dept=Dept;
    }
    void displayDetails(){
        System.out.println("employee Id : "+ empId);
        System.out.println("employee Name : "+ empName);
        System.out.println("employee Department : " + this.dept);
        System.out.println("employee Salary : " + this.salary);  
    }
  
}

