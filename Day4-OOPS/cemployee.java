public class cemployee extends Employee
{
    public static double CalculateDuration=12.0;

    public cemployee(int i, String string, String string2, double d) {
        super(i, string, string2, d);
    }

    @Override 
    public Double getSalary() {

        return CalculateDuration;
    }
}
