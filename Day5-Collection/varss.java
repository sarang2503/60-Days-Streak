
public abstract class varss {
    
    private static int idCounter=1000;
    protected final int employeeId;

    public varss(){
        this.employeeId=++idCounter;

    }
    public int getEmployeeId(){
        return this.employeeId;
    }

}
