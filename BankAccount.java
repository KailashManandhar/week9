package week9;


/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    protected int accNumber;
    protected String name;
    protected int balance;
    
    
    public BankAccount(int a, String n, int b)
    {
        this.accNumber = a;
        this.name = n;
        this.balance= b;
    }
    
    public void deposit(double amount)
    {
        balance += amount;
    }
    
    public double getBalance()
    {
        return balance;
    }
}