package week9;


/**
 * Write a description of class vechile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class vechile
{
    protected String brandName;
    protected int price;
    protected int vechileId;
    
    public vechile(String brandName, int price, int vechileId)
    {
        this.brandName = brandName;
        this.price = price;
        this.vechileId = vechileId;
    }
    
    public void display()
    {
        System.out.println(brandName + "  " + price + "  " + vechileId);
    }
    
    public double tax()
    {
        return 0.1 * price;
    }
    
    public static void main(String[] args)
    {
        car c = new car("toyota", 200000, 4,"petrol", 222);
        bike b = new bike("suzuki",20000, 022, 200);
        
        c.display();
        b.display();
    }
    
}