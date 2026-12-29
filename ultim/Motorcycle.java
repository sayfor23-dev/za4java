package ultim;

public class Motorcycle extends Vehicle implements Fuelable{
    private final int enginePower;

    Motorcycle(int id, String model, int year, int basePrice, int enginePower)
    {
        super(id, model, year, basePrice);
        this.enginePower = enginePower;
    }

    public int getEnginePower() {
        return enginePower;
    }

    @Override
    public int calculatePrice()
    {
        return getBasePrice() + enginePower * 2;
    }

    @Override
    public String getType()
    {
        return "motorcycle";
    }

    @Override
    public String refuel()
    {
        return getModel() + " refueled with gasoline";
    }
}