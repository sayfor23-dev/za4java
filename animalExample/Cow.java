package animalExample;

public class Cow extends Animal
{
    Cow(String name, int age)
    {
        super(name, age);
    }

    @Override
    public String sound()
    {
        return "Муу";
    }
}
