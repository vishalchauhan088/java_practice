/*
TASK: Learn and practice implicit casting (widening) in Java

LEARNING OBJECTIVES:
- Understand automatic type conversion
- Learn the widening hierarchy: byte → short → int → long → float → double
- Practice with char to int conversion
- Understand when implicit casting occurs

EXERCISES TO COMPLETE:
1. Try implicit casting with your own variables
2. Experiment with char to int conversion
3. Test the limits of implicit casting
4. Practice with arithmetic operations that cause implicit casting

HINT: Implicit casting happens automatically when converting to a larger data type!
*/

public class ImplicitCastingBasic {
    public static void main(String[] args) {
        // Basic implicit casting examples
        System.out.println("=== Basic Implicit Casting Examples ===");
        int i = 100;
        long l = i; // int to long (widening)
        float f = l; // long to float (widening)
        double d = f; // float to double (widening)
        System.out.println("int: " + i + ", long: " + l + ", float: " + f + ", double: " + d);
        
        // Char to int conversion
        char c = 'A';
        int charAsInt = c; // char to int (ASCII value)
        System.out.println("char 'A': " + c + ", as int: " + charAsInt);
        
        // TODO: YOUR TURN! Add your own implicit casting examples below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Try implicit casting with your own variables
        // byte smallByte = 50;
        // short smallShort = smallByte; // byte to short
        // int smallInt = smallShort;     // short to int
        // System.out.println("byte: " + smallByte + ", short: " + smallShort + ", int: " + smallInt);
        
        // Task 2: Experiment with char to int conversion
        // char myChar = 'Z';
        // int myCharAsInt = myChar;
        // System.out.println("char '" + myChar + "' as int: " + myCharAsInt);
        
        // Task 3: Test arithmetic operations that cause implicit casting
        // int num1 = 10;
        // double num2 = 5.5;
        // double result = num1 + num2; // int + double = double
        // System.out.println("int + double = " + result);
        
        // Task 4: Try with different numeric types
        // short s = 1000;
        // long longNum = s; // short to long
        // float floatNum = longNum; // long to float
        // System.out.println("short: " + s + ", long: " + longNum + ", float: " + floatNum);
        
        // Task 5: Test the limits - what happens with large numbers?
        // int largeInt = 2147483647; // Maximum int value
        // long largeLong = largeInt; // This works fine
        // float largeFloat = largeLong; // This might lose precision
        // System.out.println("large int: " + largeInt);
        // System.out.println("as long: " + largeLong);
        // System.out.println("as float: " + largeFloat);
        
        // Task 6: Practice with mixed arithmetic
        // byte b = 10;
        // int i2 = 20;
        // long l2 = 30L;
        // double result2 = b + i2 + l2; // All converted to double
        // System.out.println("byte + int + long = " + result2);
    }
}