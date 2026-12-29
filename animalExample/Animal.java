package animalExample;

public abstract class Animal implements Comparable<Animal>
{
    private String name;
    private int age;

    Animal(String name, int age)
    {
        nameValidation(name);
        ageValidation(age);
        this.name = name;
        this.age = age;
    }

    public abstract String sound();

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 100)
        ageValidation(age);
        this.age = age;
    }

    public void setName(String name) {
        nameValidation(name);
        this.name = name;
    }

    @Override
    public String toString()
    {
        return name + " (" + age + ") : " + sound();
    }

    @Override
    public int compareTo(Animal o)
    {
        return Integer.compare(this.age, o.age);
    }

    private void nameValidation(String name)
    {
        if (name.length() < 2)
        {
            throw new IllegalArgumentException(
                "Некорректное имя"
            );
        }
    }

    private void ageValidation(int age)
    {
        if (age < 0 || age > 100)
        {
            throw new IllegalArgumentException(
                "Некорректный возраст"
            );
        }
    }

}
