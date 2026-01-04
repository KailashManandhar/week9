package week9;


/**
 * Write a description of class payroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class payroll
{
    public static void main(String[] args)
    {
        PermanentEmployee par = new PermanentEmployee(01, "hari krishna", 20000, 1200, 3000);
        ContractEmployee con = new ContractEmployee(02, "ram bahadur", 10000, 120);
        
        
        par.display();
        System.out.println(par.totalSalary());
        con.display();
        System.out.println(con.totalSalary());
    }
}