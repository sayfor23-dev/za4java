package animalExample;

import java.util.Scanner;
import java.util.Arrays;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        while (true)
        {
            try
            {
                int n = in.nextInt();
                if (n <= 0)
                {
                    throw new IllegalArgumentException(
                        "Число должно быть больше 0"
                    );
                }
                break;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Ошибка: " + e.getMessage());
            }
            catch (InputMismatchException e)
            {
                System.out.println("Число должно быть целым и положительным");
                in.next();
            }
        }
        Animal[] animals = new Animal[n];
        for (int i = 0; i < n; i++)
        {
            String type = in.next();
            String name = in.next();
            int age = in.nextInt();
            try
            {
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
            catch (IllegalArgumentException e)
            {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        in.close();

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
