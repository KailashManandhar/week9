package week9;


/**
 * Write a description of class staff here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class staff extends person
{
    protected int workingHours, rate;
    
    public staff(int id, int salary, String name, String college, int workingHours, int rate)
    {
        super(id,salary,name,college);
        this.workingHours = workingHours;
        this.rate = rate;
    }
    
    public double calc_salary()
    {
        return workingHours * rate;
    }
}