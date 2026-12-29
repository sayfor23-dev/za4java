package ultim;

import java.util.Objects;

public abstract class Vehicle implements Comparable<Vehicle>{
    private final int id;
    private String model;
    private int year;
    private int basePrice;
    private static int totalCount = 0;

    Vehicle(int id, String model, int year, int basePrice)
    {
        this.id = id;
        this.model = model;
        this.year = year;
        this.basePrice = basePrice;
        ++totalCount;
    }

    public abstract int calculatePrice();

    public abstract String getType();

    public static int getTotalCount() {
        return totalCount;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString()
    {
        return getType() + " " + getModel() + " (" + getYear() + ") - " + calculatePrice();
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
        {
            return true;
        }
        if (o == null || getClass() != o.getClass())
        {
            return false;
        }
        Vehicle other = (Vehicle) o;
        return this.id == other.id;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Vehicle other)
    {
        int res = Integer.compare(this.calculatePrice(), other.calculatePrice());
        if (res != 0)
        {
            return res;
        }
        return Integer.compare(this.id, other.id);
    }

}
