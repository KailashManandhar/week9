package week9;


/**
 * Write a description of class employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class employee
{
    protected int id;
    protected String name;
    protected int salary;
    
    public employee(int id, String nm, int s)
    {
        this.id = id;
        this.name = nm;
        this.salary = s;
    }
    
    public double bonus()
    {
        return 0.1 * salary;
    }
    
    void display()
    {
        System.out.println(id + "  " + name + "  " + salary);
    }
}