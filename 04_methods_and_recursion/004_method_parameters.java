/*
Method with multiple parameters and edge cases.
*/

public class MethodParameters {
    public static void printDetails(String name, int age) {
        if (name == null || name.isEmpty()) {
            System.out.println("Name missing");
        } else if (age < 0) {
            System.out.println("Invalid age");
        } else {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        printDetails("Alice", 25);
        printDetails("", 30);
        printDetails("Bob", -1);
    }
}