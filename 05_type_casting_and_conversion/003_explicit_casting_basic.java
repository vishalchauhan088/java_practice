/*
TASK: Learn and practice explicit casting (narrowing) in Java

LEARNING OBJECTIVES:
- Understand explicit casting with parentheses
- Learn about data loss during narrowing conversions
- Practice casting between different numeric types
- Understand when explicit casting is required

EXERCISES TO COMPLETE:
1. Try explicit casting with different data types
2. Observe data loss during narrowing
3. Practice casting with large numbers
4. Test casting with negative numbers
5. Understand the risks of explicit casting

HINT: Explicit casting can cause data loss when converting to smaller types!
*/

public class ExplicitCastingBasic {
    public static void main(String[] args) {
        // Basic explicit casting examples
        System.out.println("=== Basic Explicit Casting ===");
        double d = 123.456;
        int i = (int) d; // double to int (truncates decimal part)
        byte b = (byte) i; // int to byte
        System.out.println("double: " + d + ", int: " + i + ", byte: " + b);
        
        // TODO: YOUR TURN! Add your own explicit casting experiments below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Try casting with different decimal numbers
        // double pi = 3.14159;
        // int piInt = (int) pi;
        // System.out.println("pi: " + pi + ", as int: " + piInt);
        
        // Task 2: Test casting with large numbers
        // long bigNumber = 1234567890L;
        // int bigInt = (int) bigNumber;
        // short bigShort = (short) bigNumber;
        // byte bigByte = (byte) bigNumber;
        // System.out.println("long: " + bigNumber);
        // System.out.println("as int: " + bigInt);
        // System.out.println("as short: " + bigShort);
        // System.out.println("as byte: " + bigByte);
        
        // Task 3: Test casting with negative numbers
        // double negativeDouble = -123.456;
        // int negativeInt = (int) negativeDouble;
        // System.out.println("negative double: " + negativeDouble);
        // System.out.println("as int: " + negativeInt);
        
        // Task 4: Test casting with numbers that exceed byte range
        // int largeInt = 300;
        // byte largeByte = (byte) largeInt;
        // System.out.println("large int: " + largeInt);
        // System.out.println("as byte: " + largeByte);
        // System.out.println("Why is the result different?");
        
        // Task 5: Test casting with char to int
        // char letter = 'A';
        // int letterAsInt = (int) letter;
        // System.out.println("char: " + letter);
        // System.out.println("as int: " + letterAsInt);
        
        // Task 6: Test casting with int to char
        // int number = 65;
        // char numberAsChar = (char) number;
        // System.out.println("int: " + number);
        // System.out.println("as char: " + numberAsChar);
        
        // Task 7: Test casting with float to int
        // float floatNum = 99.99f;
        // int floatAsInt = (int) floatNum;
        // System.out.println("float: " + floatNum);
        // System.out.println("as int: " + floatAsInt);
        
        // Task 8: Demonstrate data loss with large numbers
        // System.out.println("\n=== Data Loss Demonstration ===");
        // long veryLarge = 9223372036854775807L; // Maximum long value
        // int largeAsInt = (int) veryLarge;
        // System.out.println("very large long: " + veryLarge);
        // System.out.println("as int: " + largeAsInt);
        // System.out.println("Notice the data loss!");
        
        // Task 9: Test casting with arithmetic operations
        // double result = 10.5 + 20.3;
        // int resultAsInt = (int) result;
        // System.out.println("double result: " + result);
        // System.out.println("as int: " + resultAsInt);
    }
}