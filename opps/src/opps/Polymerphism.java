package opps;

// Parent class
class Person {

    // Static method (cannot be overridden)
    public static void behaviour() {
        System.out.println("Hi, this is Person");
    }

    // Method Overloading
    public String identification(String name, int age) {
        return "Name: " + name + ", Age: " + age;
    }

    public String identification(String name, int age, double height) {
        return "Name: " + name + ", Age: " + age + ", Height: " + height;
    }
}

// Child class
class Father extends Person {

    // Static method hiding (NOT overriding)
    public static void behaviour() {
        System.out.println("Hi, this is Father");
    }

    // Method Overriding
    @Override
    public String identification(String name, int age) {
        return "Father Name: " + name + ", Age: " + age;
    }
}

// Main class
public class PolymorphismDemo {

    public static void main(String[] args) {

        // Parent reference, Parent object
        Person p1 = new Person();
        Person.behaviour();  // Person behaviour
        System.out.println(p1.identification("Reddy", 25));
        System.out.println(p1.identification("Reddy", 25, 5.6));

        System.out.println("-------------");

        // Parent reference, Child object (runtime polymorphism)
        Person p2 = new Father();
        Person.behaviour();   // Person behaviour (static)
        System.out.println(p2.identification("Ramesh", 45)); // Father method

        System.out.println("-------------");

        // Child reference, Child object
        Father f = new Father();
        Father.behaviour();   // Father behaviour
        System.out.println(f.identification("Suresh", 50));
    }
}
