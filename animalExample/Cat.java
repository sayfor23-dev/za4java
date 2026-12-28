package animalExample;

public class Cat extends Animal implements iPet
{
    Cat(String name, int age)
    {
        super(name, age);
    }

    @Override
    public String sound()
    {
        return "Мяу";
    }

    @Override
    public String play()
    {
        return "месит тесто";
    }
}
