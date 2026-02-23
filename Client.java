/*
 * Demonstrates:
 * 1. Inheritance
 * 2. Method Overriding
 */

// Parent Class
class Parent {

    void property() {
        System.out.println("Property Automatically Goes to Child");
    }

    void career() {
        System.out.println("Doctor");
    }
}

// Child Class
class Child extends Parent {

    @Override
    void career() {
        System.out.println("Engineer");
    }
}

// Main Class
public class Client {

    public static void main(String[] args) {

        // Parent object
        Parent obj1 = new Parent();
        obj1.property();
        obj1.career();

        System.out.println("------------------");

        // Child object
        Child obj2 = new Child();
        obj2.property();   // inherited method
        obj2.career();     // overridden method

        System.out.println("------------------");

        // Runtime Polymorphism
        Parent obj3 = new Child();
        obj3.property();   // Parent method
        obj3.career();     // Child method (dynamic binding)
    }
}
