/*
TASK: Learn and practice basic switch statements in Java

LEARNING OBJECTIVES:
- Understand switch statement syntax and structure
- Learn about case labels and default case
- Practice with different data types in switch
- Understand break statements and fallthrough
- Learn about switch expressions (Java 14+)

EXERCISES TO COMPLETE:
1. Create different switch statement patterns
2. Practice with different data types
3. Understand fallthrough behavior
4. Use switch with strings and enums
5. Create switch expressions

HINT: Switch statements are great for multiple conditional branches!
*/

public class SwitchBasic {
    public static void main(String[] args) {
        // Basic switch statement example
        System.out.println("=== Basic Switch Statement ===");
        int day = 2;
        switch (day) {
            case 1: 
                System.out.println("Monday"); 
                break;
            case 2: 
                System.out.println("Tuesday"); 
                break;
            case 3: 
                System.out.println("Wednesday"); 
                break;
            case 4: 
                System.out.println("Thursday"); 
                break;
            case 5: 
                System.out.println("Friday"); 
                break;
            case 6: 
            case 7: 
                System.out.println("Weekend"); 
                break;
            default: 
                System.out.println("Invalid day"); 
                break;
        }
        
        // TODO: YOUR TURN! Add your own switch statement practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Create a switch statement for seasons
        // int month = 3;
        // System.out.println("=== Season Switch ===");
        // switch (month) {
        //     case 12:
        //     case 1:
        //     case 2:
        //         System.out.println("Winter");
        //         break;
        //     case 3:
        //     case 4:
        //     case 5:
        //         System.out.println("Spring");
        //         break;
        //     case 6:
        //     case 7:
        //     case 8:
        //         System.out.println("Summer");
        //         break;
        //     case 9:
        //     case 10:
        //     case 11:
        //         System.out.println("Fall");
        //         break;
        //     default:
        //         System.out.println("Invalid month");
        // }
        
        // Task 2: Create a switch statement with char
        // char grade = 'B';
        // System.out.println("=== Grade Switch ===");
        // switch (grade) {
        //     case 'A':
        //         System.out.println("Excellent!");
        //         break;
        //     case 'B':
        //         System.out.println("Good job!");
        //         break;
        //     case 'C':
        //         System.out.println("Satisfactory");
        //         break;
        //     case 'D':
        //         System.out.println("Needs improvement");
        //         break;
        //     case 'F':
        //         System.out.println("Failed");
        //         break;
        //     default:
        //         System.out.println("Invalid grade");
        // }
        
        // Task 3: Create a switch statement with String (Java 7+)
        // String color = "blue";
        // System.out.println("=== Color Switch ===");
        // switch (color.toLowerCase()) {
        //     case "red":
        //         System.out.println("Red is the color of passion");
        //         break;
        //     case "blue":
        //         System.out.println("Blue is the color of the sky");
        //         break;
        //     case "green":
        //         System.out.println("Green is the color of nature");
        //         break;
        //     case "yellow":
        //         System.out.println("Yellow is the color of sunshine");
        //         break;
        //     default:
        //         System.out.println("Unknown color");
        // }
        
        // Task 4: Demonstrate fallthrough behavior
        // int number = 2;
        // System.out.println("=== Fallthrough Example ===");
        // switch (number) {
        //     case 1:
        //         System.out.println("One");
        //         // No break - fallthrough!
        //     case 2:
        //         System.out.println("Two");
        //         // No break - fallthrough!
        //     case 3:
        //         System.out.println("Three");
        //         break;
        //     default:
        //         System.out.println("Other number");
        // }
        
        // Task 5: Create a switch expression (Java 14+)
        // int score = 85;
        // System.out.println("=== Switch Expression ===");
        // String result = switch (score / 10) {
        //     case 10, 9 -> "A";
        //     case 8 -> "B";
        //     case 7 -> "C";
        //     case 6 -> "D";
        //     default -> "F";
        // };
        // System.out.println("Grade: " + result);
        
        // Task 6: Create a switch statement for calculator operations
        // char operator = '+';
        // int a = 10, b = 5;
        // System.out.println("=== Calculator Switch ===");
        // switch (operator) {
        //     case '+':
        //         System.out.println(a + " + " + b + " = " + (a + b));
        //         break;
        //     case '-':
        //         System.out.println(a + " - " + b + " = " + (a - b));
        //         break;
        //     case '*':
        //         System.out.println(a + " * " + b + " = " + (a * b));
        //         break;
        //     case '/':
        //         if (b != 0) {
        //             System.out.println(a + " / " + b + " = " + (a / b));
        //         } else {
        //             System.out.println("Cannot divide by zero");
        //         }
        //         break;
        //     default:
        //         System.out.println("Invalid operator");
        // }
        
        // Task 7: Create a switch statement for traffic light
        // String light = "yellow";
        // System.out.println("=== Traffic Light Switch ===");
        // switch (light.toLowerCase()) {
        //     case "red":
        //         System.out.println("Stop!");
        //         break;
        //     case "yellow":
        //         System.out.println("Slow down!");
        //         break;
        //     case "green":
        //         System.out.println("Go!");
        //         break;
        //     default:
        //         System.out.println("Invalid light color");
        // }
        
        // Task 8: Create a switch statement with enum
        // enum Direction { NORTH, SOUTH, EAST, WEST }
        // Direction dir = Direction.NORTH;
        // System.out.println("=== Direction Switch ===");
        // switch (dir) {
        //     case NORTH:
        //         System.out.println("Heading North");
        //         break;
        //     case SOUTH:
        //         System.out.println("Heading South");
        //         break;
        //     case EAST:
        //         System.out.println("Heading East");
        //         break;
        //     case WEST:
        //         System.out.println("Heading West");
        //         break;
        // }
    }
}