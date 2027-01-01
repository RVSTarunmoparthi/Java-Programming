package oop;

public class InheritanceExample {
    static class Animal {
        void eat() { System.out.println("Eating"); }
    }

    static class Dog extends Animal {
        void bark() { System.out.println("Barking"); }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}
