package ultim;

import java.util.Comparator;

public class ModelComparator implements Comparator<Vehicle>{
    @Override
    public int compare(Vehicle a, Vehicle b)
    {
        return a.getModel().compareTo(b.getModel());
    }
}
