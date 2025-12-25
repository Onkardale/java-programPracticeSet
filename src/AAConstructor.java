//A constructor in Java is a special method used to initialize objects.
// It has the same name as the class and does not have a return type

class Person {
    String name;
    int age;

    // Constructor
    Person(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name:  " + name);
        System.out.println("Age:   " + age);
    }
}

public class AAConstructor{
    public static void main(String[] args) {
        // Create object and call constructor
        Person p1 = new Person("Onkar", 20);
        p1.display();
    }
}

