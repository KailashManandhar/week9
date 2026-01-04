package week9;


/**
 * Write a description of class teacher here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class teacher extends person
{
    protected String subject;
    protected int bonus;
    
    public teacher(int id, int salary, String name, String college, String subject, int bonus)
    {
        super(id,salary,name,college);
        this.subject = subject;
        this.bonus = bonus;
    }
    
    
    public double calculateAnnualSalary()
    {
        return super.annualSalary() + this.bonus;
    }
}