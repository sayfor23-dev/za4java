package ultim;

public class Bicycle extends Vehicle{
    
    Bicycle(int id, String model, int year, int basePrice)
    {
        super(id, model, year, basePrice);
    }

    @Override
    public int calculatePrice()
    {
        return getBasePrice();
    }

    @Override
    public String getType()
    {
        return "bicycle";
    }
}
