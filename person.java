package week9;


/**
 * Write a description of class person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class person
{
    protected int id, salary;
    protected String name;
    protected static String college;
    
    public person(int id, int salary, String name, String college)
    {
        this.id = id;
        this.salary = salary;
        this.name = name;
        this.college = college;
    }
    
    public double annualSalary()
    {
        return salary * 12;
    }
    public static void main(String[] args)
    {
        teacher t = new teacher(1,10000, "rohit", "islington", "programming", 2000);
        System.out.println( t.annualSalary());
        staff s = new staff(2,20000,"susmita","islington", 7, 10);
        System.out.println(s.calc_salary());
    }
    
    
    
}