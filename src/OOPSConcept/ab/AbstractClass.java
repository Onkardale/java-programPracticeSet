package OOPSConcept.ab;


abstract class Vehicle {
    abstract void start(); // abstract method (no body)

    void stop() { // normal method (with body)
        System.out.println("Vehicle stopped");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car starts with key");
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();  // Car starts with key
        v.stop();   // Vehicle stopped
    }
}


