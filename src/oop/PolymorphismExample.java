package oop;

public class PolymorphismExample {
    static class Animal {
        void sound() { System.out.println("Animal sound"); }
    }

    static class Dog extends Animal {
        @Override
        void sound() { System.out.println("Bark"); }
    }

    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();
    }
}
