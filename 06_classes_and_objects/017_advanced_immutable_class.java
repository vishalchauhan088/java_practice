/*
Advanced: Design an immutable class.
Generalized concept: Immutable classes prevent modification after creation, useful for thread safety.
*/

final class ImmutablePerson {
    private final String name;
    private final int age;

    public ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() { return name; }
    public int getAge() { return age; }
}

public class AdvancedImmutableClass {
    public static void main(String[] args) {
        ImmutablePerson p = new ImmutablePerson("Alice", 30);
        System.out.println(p.getName() + ", " + p.getAge());
    }
}