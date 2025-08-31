/*
Demonstrate switch fall-through (no break).
*/

public class SwitchFallthrough {
    public static void main(String[] args) {
        int day = 1;
        switch (day) {
            case 1: System.out.println("Monday");
            case 2: System.out.println("Tuesday");
            case 3: System.out.println("Wednesday");
            default: System.out.println("Other day");
        }
    }
}