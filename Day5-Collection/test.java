import java.util.*;

public class test {
    public static void main(String[] args){
        List<String> people=new ArrayList<>();
        people.add("John");
        people.add("Alice");
        people.add("Bob");
        people.add("Eve");
        people.add("Charlie");
        people.add("David");
        people.add("Frank");
        
        System.out.println(people);
        for(String name:people)
        {
            System.out.println(name);
        }
        
        Set<String> uniqueNames=new HashSet<>();
        uniqueNames.add("john");
        uniqueNames.add("alice");
        uniqueNames.add("bob");
        uniqueNames.add("john");
        uniqueNames.add("charlie");
        uniqueNames.add("alice");
        uniqueNames.add("frank");

        System.out.println(uniqueNames);
    }
}
