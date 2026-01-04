package week9;


/**
 * Write a description of class PermanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends employee
{
    protected int HRA;
    protected int DA;
    
    public PermanentEmployee(int id, String name, int salary, int h, int d)
    {
        super(id, name , salary);
        this.HRA = h;
        this.DA = d;
    }
    
    
    
    public double totalSalary()
    {
        return HRA + DA + salary + bonus();
    }
}