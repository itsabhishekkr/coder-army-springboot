// package Generic_26_03_2026;
import java.util.*;
public class Demo2 {
    public static void main(String[] args) {
        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new Dog());

        fun(dogs);

        // List<Animal> animals = new ArrayList<>();
        // animals.add(new Animal());
        // animals.add(new Animal());

        // fun(animals);
        
    }
    // static void fun(List<Animal> animals){
    //     for(Animal animal : animals){
    //         animal.eat();
    //     }
    // }
    static void fun(List<?> values){
        // for(Object obj : values){
        //    System.out.println(obj.getClass().getName());
        // }


        // values.add(10); // compile time error
        // values.add(new Animal()); // runtime error

        

    }

}


class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}