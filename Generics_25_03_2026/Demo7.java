// package Generics_25_03_2026;

public class Demo7 {
    public static void main(String[] args) {
        // // case - 1
        // Box<Integer> intBox = new Box<>(10);
        // System.out.println(intBox.getValue()); // 10
        // Box<Animal> animalBox = new Box<>(new Animal());
        // System.out.println(animalBox.getValue()); // Animal@15db9742

        // Box<Dog> dogBox = new Box<>(new Dog());
        // System.out.println(dogBox.getValue()); // Dog@6d06d69c

        // case - 2
        // // Box<Integer> intBox = new Box<>(10); // compile time error

        // // System.out.println(intBox.getValue()); // 10
        // Box<Animal> animalBox = new Box<>(new Animal());
        // System.out.println(animalBox.getValue()); // Animal@15db9742
        // Box<Dog> dogBox = new Box<>(new Dog());
        // System.out.println(dogBox.getValue()); // Dog@6d06d69c

            // case - 3
        // Box<Animal> animalBox = new Box<>(new Animal()); // compile time error
        // Box<Dog> dogBox = new Box<>(new Dog()); // compile time error
        Box<Fish> fishBox = new Box<>(new Fish());
        System.out.println(fishBox.getValue()); // Fish@15db9742


    }
}
// // case - 1
// class Box<T> {
//     T value;

//     Box(T value) {
//         this.value = value;
//     }

//     T getValue() {
//         return value;
//     }
// }

// // case - 2

// class Box<T extends Animal> {
//     T value;

//     Box(T value) {
//         this.value = value;
//     }

//     T getValue() {
//         return value;
//     }
// }

// case - 3

class Box<T extends Animal & Swinmable> {
    T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

interface Swinmable {
    void swim();
    
}

class Fish extends Animal implements Swinmable {
    public void swim() {
        System.out.println("Fish is swimming");
    }
}