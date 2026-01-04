package week9;


/**
 * Write a description of class scooter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bike extends vechile
{
    protected int engineCapacity;
    public bike(String brandNme, int price,int id, int engine)
    {
        super(brandNme, price, id);
        this.engineCapacity = engine;
    }
    
    public double biketax()
    {
        return super.price + tax();
    }
}