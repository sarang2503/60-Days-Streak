public class pemployee extends Employee{ 
    private int Bonus=10000;

    @Override
    public Double getSalary() {
        
        return super.getSalary()+Bonus;
    }

    public pemployee(int i,String n, String d, Double s){
        super(i,n,d,s);
    }
    
}
