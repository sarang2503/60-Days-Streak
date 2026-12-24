package Day6StreamAPI;
import java.util.*;
import java.util.stream.Collectors;
public class test {
public static void main(String[] args){
    List<Employees> emps= Arrays.asList(
        new Employees(101, "Rahul", "IT", 50000),
    new Employees(102, "Amit", "HR", 35000),
    new Employees(103, "Priya", "IT", 65000),
    new Employees(104, "Sneha", "Finance", 45000),
    new Employees(105, "Raj", "IT", 30000)
    );



    //Employee earinging more that 40k

    emps.stream().filter(e->e.getSalary() > 40000)
    .forEach(e-> System.out.println(e.getName()));

    List<String> empnames=emps.stream().map(e->e.getName()).toList();
    System.out.println(empnames);

    ArrayList<String> ITEmployee=emps.stream().filter(e->"IT".equals(e.getDepartment())).map(e->e.getName()).collect(Collectors.toCollection(ArrayList::new));
    System.out.println(ITEmployee);


}
}
