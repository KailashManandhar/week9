 package week9;


/**
 * Write a description of class CurrentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CurrentAccount extends BankAccount
{
    protected int draftLimit;
    
    public CurrentAccount(int accNum, String nm, int b, int r)
    {
        super(accNum,nm,b);
        this.draftLimit = r;
    }
    
    public boolean withdraw(double amount)
    {
        if (amount <= balance + draftLimit)
        {
            balance -= amount;
            return true;
        }
        return false;
    }
}