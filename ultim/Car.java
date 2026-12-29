package ultim;

public class Car extends Vehicle implements Fuelable{
    private final int seats;

    Car(int id, String model, int year, int basePrice, int seats)
    {
        super(id, model, year, basePrice);
        this.seats = seats;    
    }

    public int getSeats() {
        return seats;
    }

    @Override
    public int calculatePrice()
    {
        return getBasePrice() + seats * 10;
    }

    @Override
    public String getType()
    {
        return "car";
    }

    @Override
    public String refuel()
    {
        return getModel() + " refueled with gasoline";
    }
}