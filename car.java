package week9;


/**
 * Write a description of class car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class car extends vechile
{
    private int doors;
    private String fuel;
    
    public car(String brandNme, int price, int doors, String f, int id)
    {
        super(brandNme, price, id);
        this.doors = doors;
        this.fuel = f;
    }
    
    public double finaltax()
    {
        return (super.price +tax() ) * 1.05;
    }
}