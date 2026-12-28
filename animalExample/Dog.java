package animalExample;

public class Dog extends Animal implements iPet 
{
    Dog(String name, int age)
    {
        super(name, age);
    }

    @Override
    public int getAge()
    {
        return super.getAge();
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public void setAge(int age) {
        super.setAge(age);
    }

    @Override
    public void setName(String name) {
        super.setName(name);
    }

    @Override
    public void sound()
    {
        System.out.println("Гау гау");
    }

    @Override
    public void play()
    {
        System.out.println("Взял в зубы палку");
    }
}
