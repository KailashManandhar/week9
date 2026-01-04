package week9;


/**
 * Write a description of class ContractEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContractEmployee extends employee
{
    protected int days;
    public ContractEmployee(int id, String name, int salary, int days)
    {
        super(id,name,salary);
        this.days = days;
    }
    
    public double totalSalary()
    {
        return salary * days;
    }
}