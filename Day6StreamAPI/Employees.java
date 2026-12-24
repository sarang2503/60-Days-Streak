package Day6StreamAPI;
public class Employees {
    private int Id;
    private String Name;
    private String Department;
    private double Salary;

    Employees(int Id, String Name, String Department, double Salary){
        this.Id=Id;
        this.Name=Name;
        this.Department=Department;
        this.Salary=Salary;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public String getDepartment() {
        return Department;
    }

    public double getSalary() {
        return Salary;
    }


}
