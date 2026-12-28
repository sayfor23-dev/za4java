package animalExample;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Animal[] animals = new Animal[n];
        for (int i = 0; i < n; i++)
        {
            String type = in.next();
            String name = in.next();
            int age = in.nextInt();
            if type.equals("dog")
            {
                animals[i] = new Dog(name, age);
            }
            else if (type.equals("cat"))
            {
                animals[i] = new Cat(name, age);
            }
            else
            {
                animals[i] = new Cow(name, age);
            }
        }
        for (int i = 0; i < n; i++)
        {
            if (t)
        }
    }
}
