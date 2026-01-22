package com.objects_and_classes.overriding;

class Animal {
    public void move() {
        System.out.println("Animals can move");
    }
}

class Dog extends Animal {
    @Override
    public void move() {
        System.out.println("Dogs can walk and run");
    }
    public void bark() {
        System.out.println("Dogs can bark");
    }
}

public class TestDog {

    public static void main(String args[]) {
        Animal a = new Animal();   // Animal reference and object
        Animal b = new Dog();   // Animal reference but Dog object

        a.move();   // runs the method in Animal class

        b.move();   // runs the method in Dog class

        System.out.println(a instanceof Dog);
        System.out.println(b instanceof Dog);
        ((Dog) b).bark();

    }
}
