package animalExample;

public class Cat extends Animal implements iPet
{
    Cat(String name, int age)
    {
        super(name, age);
    }

    @Override
    public int getAge() {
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
        System.out.println("Мяу");
    }

    @Override
    public void play()
    {
        System.out.println("Кусает пятки");
    }
}
