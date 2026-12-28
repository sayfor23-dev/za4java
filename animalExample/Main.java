package animalExample;

import java.util.Scanner;
import java.util.Arrays;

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
            if (type.equals("dog"))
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
            System.out.println(animals[i]);
        }
        boolean hasPets = false;
        for (Animal a : animals)
        {
            if (a instanceof iPet)
            {
                if (!hasPets)
                {
                    System.out.println("Pets:");
                    hasPets = true;
                }
                System.out.println(((iPet) a).play());
            }
        }
        Arrays.sort(animals);
        Animal oldest = animals[animals.length - 1];
        System.out.println("Oldest: " + oldest.getName());
    }
}
