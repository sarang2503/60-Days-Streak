public class Main{
    public static void main(String[] args){
        Employee emp1=new pemployee(101,"Rahul", "IT", 50000.0);
        Employee emp2=new cemployee(102, "Priya", "HR", 40000.0);

        emp1.Display();
        emp2.Display();
}
}

class Employee{
    private int empId;
    private String empName;
    private String Department;
    private Double Salary;
    public Employee(){
        this.empId=0;
        this.empName="notset";
        this.Department="";
        this.Salary=0.0;
    }
    public Employee(int i,String n, String d, Double s){
        this.empId=i;
        this.empName=n;
        this.Department=d;
        this.Salary=s;
    }

    public int getEmpid(){
        return empId;
    }
    public String getEmpName(){
        return empName;
    }
    public String getDepartment(){
        return Department;
    }
    public Double getSalary(){
        return Salary;
    }
    public void setEmpId(int empId){
        this.empId=empId;
    }
    public void setEmpName(String empName){
        this.empName=empName;
    }
    public void setDepartment(String Department){
        this.Department=Department;
    }
    public void setSalary(Double Salary){
        this.Salary=Salary;
    }
    public void Display(){
        System.out.println("Employee Id: "+empId);
        System.out.println("Employee Name: "+empName);
        System.out.println("Department: "+Department);
        System.out.println("Salary: "+getSalary());
    }

}
