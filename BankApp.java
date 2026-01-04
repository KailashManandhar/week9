package week9;


/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{
    public static void main(String[] args)
    {
        SavingAccount s = new SavingAccount(234, "hari", 223234, 13);
        CurrentAccount c = new CurrentAccount(123,"kailash",1000000, 20000);
        
        System.out.println(c.getBalance());
        System.out.println(c.withdraw(12000));
        System.out.println(c.getBalance());
        c.deposit(12000);
        System.out.println(c.getBalance());
    }
}