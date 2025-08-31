/*
TASK: Learn and practice primitive data types in Java

LEARNING OBJECTIVES:
- Understand all 8 primitive data types in Java
- Learn their default values and ranges
- Practice declaring and initializing variables
- Understand type-specific suffixes (L, f, d)

EXERCISES TO COMPLETE:
1. Declare variables of all primitive types with your own values
2. Try different ranges and edge cases
3. Experiment with type suffixes
4. Print the size and range of each type
5. Try arithmetic operations with different types

HINT: Java has 8 primitive types: byte, short, int, long, float, double, char, boolean!
*/

public class PrimitiveTypesDeclaration {
    public static void main(String[] args) {
        // Basic primitive type declarations
        System.out.println("=== Basic Primitive Types ===");
        byte b = 1;
        short s = 2;
        int i = 3;
        long l = 4L;
        float f = 5.5f;
        double d = 6.6;
        char c = 'A';
        boolean bool = true;
        
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);
        
        // TODO: YOUR TURN! Add your own primitive type practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Declare your own variables with different values
        // byte myByte = 127; // Maximum byte value
        // short myShort = 32767; // Maximum short value
        // int myInt = 2147483647; // Maximum int value
        // long myLong = 9223372036854775807L; // Maximum long value
        // float myFloat = 3.14159f;
        // double myDouble = 3.14159265359;
        // char myChar = 'Z';
        // boolean myBoolean = false;
        
        // Task 2: Print your variables
        // System.out.println("myByte: " + myByte);
        // System.out.println("myShort: " + myShort);
        // System.out.println("myInt: " + myInt);
        // System.out.println("myLong: " + myLong);
        // System.out.println("myFloat: " + myFloat);
        // System.out.println("myDouble: " + myDouble);
        // System.out.println("myChar: " + myChar);
        // System.out.println("myBoolean: " + myBoolean);
        
        // Task 3: Try arithmetic operations
        // int sum = myInt + 1;
        // double product = myFloat * myDouble;
        // System.out.println("sum: " + sum);
        // System.out.println("product: " + product);
        
        // Task 4: Experiment with char arithmetic
        // char nextChar = (char)(myChar + 1);
        // int charAsInt = myChar;
        // System.out.println("nextChar: " + nextChar);
        // System.out.println("charAsInt: " + charAsInt);
        
        // Task 5: Try boolean operations
        // boolean result = myBoolean && true;
        // boolean result2 = myBoolean || true;
        // System.out.println("result: " + result);
        // System.out.println("result2: " + result2);
        
        // Task 6: Test type conversion
        // int intFromByte = myByte;
        // double doubleFromFloat = myFloat;
        // System.out.println("intFromByte: " + intFromByte);
        // System.out.println("doubleFromFloat: " + doubleFromFloat);
    }
}