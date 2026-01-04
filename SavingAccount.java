package week9;


/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends BankAccount
{
    protected int rate;
    
    public SavingAccount(int a, String n, int b, int r)
    {
        super(a,n,b);
        this.rate = r;
    }
    
    public double calculateInterest()
    {
        return getBalance() * rate / 100;
    }
}