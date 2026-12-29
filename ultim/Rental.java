package ultim;

import java.util.ArrayList;
import java.util.List;

public class Rental {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public boolean addVehicle(Vehicle vehicle)
    {
        if (vehicles.contains(vehicle))
        {
            return false;
        }
        return vehicles.add(vehicle);
    }

    public boolean removeVehicle(Vehicle vehicle)
    {
        if (!vehicles.contains(vehicle))
        {
            return false;
        }
        return vehicles.remove(vehicle);
    }

    public int getCount()
    {
        return vehicles.size();
    }

    public Vehicle findModel(String model)
    {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getModel().equals(model))
            {
                return vehicle;
            }
        }
        return null;
    }

    public Vehicle getMostExpensive()
    {
        int mostExp = -1;
        Vehicle expVeh = null;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.calculatePrice() > mostExp)
            {
                mostExp = vehicle.calculatePrice();
                expVeh = vehicle;
            }
        }
        return expVeh;
    }

    public Vehicle getOldest()
    {
        int oldest = Integer.MAX_VALUE;
        Vehicle oldVeh = null;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getYear() < oldest)
            {
                oldest = vehicle.getYear();
                oldVeh = vehicle;
            }
        }
        return oldVeh;
    }

    public List<Vehicle> getFuelableVehicles()
    {
        List<Vehicle> fuelVehs = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof Fuelable)
            {
                fuelVehs.add(vehicle);
            }
        }
        return fuelVehs;
    }

    public List<Vehicle> getCheaperThan(int price)
    {
        List<Vehicle> cheaper = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.calculatePrice() < price)
            {
                cheaper.add(vehicle);
            }
        }
        return cheaper;
    }

    
}
