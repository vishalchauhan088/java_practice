/*
Advanced: Implement custom conversion from String to custom object.
Generalized concept: Custom conversion logic is needed for non-standard types.
*/

class Person {
    String name;
    int age;
    public Person(String name, int age) { this.name = name; this.age = age; }
    public static Person fromString(String s) {
        String[] parts = s.split(",");
        return new Person(parts[0], Integer.parseInt(parts[1]));
    }
    public String toString() { return name + " (" + age + ")"; }
}

public class AdvancedCustomConversion {
    public static void main(String[] args) {
        Person p = Person.fromString("Alice,30");
        System.out.println("Person: " + p);
    }
}