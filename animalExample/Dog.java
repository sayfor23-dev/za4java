package animalExample;

public class Dog extends Animal implements iPet 
{
    Dog(String name, int age)
    {
        super(name, age);
    }

    @Override
    public String sound()
    {
        return "Гай гау";
    }

    @Override
    public String play()
    {
        return "Играется с мячиком";
    }
}
