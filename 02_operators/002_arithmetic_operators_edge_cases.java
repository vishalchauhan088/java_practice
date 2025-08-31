/*
TASK: Learn and practice arithmetic operator edge cases in Java

LEARNING OBJECTIVES:
- Understand division by zero behavior for different types
- Learn about integer overflow and underflow
- Practice with floating-point precision issues
- Understand arithmetic exception handling
- Learn about NaN and Infinity values

EXERCISES TO COMPLETE:
1. Test division by zero with different data types
2. Experiment with integer overflow scenarios
3. Practice with floating-point edge cases
4. Create absurd arithmetic combinations
5. Test boundary conditions and limits

HINT: Edge cases often reveal the true behavior of programming languages!
*/

public class ArithmeticOperatorsEdgeCases {
    public static void main(String[] args) {
        // Basic edge cases
        System.out.println("=== Basic Edge Cases ===");
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Division by zero throws ArithmeticException for int.");
        }

        double y = 10.0 / 0;
        System.out.println("Division by zero for double: " + y);

        int max = Integer.MAX_VALUE;
        System.out.println("Overflow: " + (max + 1));
        
        // TODO: YOUR TURN! Add your own edge case experiments below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Test division by zero with different types
        // System.out.println("=== Division by Zero Tests ===");
        // try {
        //     byte b = 10;
        //     byte result = (byte)(b / 0);
        // } catch (ArithmeticException e) {
        //     System.out.println("byte division by zero: " + e.getMessage());
        // }
        // 
        // try {
        //     short s = 10;
        //     short result = (short)(s / 0);
        // } catch (ArithmeticException e) {
        //     System.out.println("short division by zero: " + e.getMessage());
        // }
        // 
        // float f = 10.0f / 0;
        // System.out.println("float division by zero: " + f);
        // 
        // long l = 10L / 0;
        // System.out.println("long division by zero: " + l);
        
        // Task 2: Test integer overflow scenarios
        // System.out.println("\n=== Integer Overflow Tests ===");
        // int min = Integer.MIN_VALUE;
        // System.out.println("MIN_VALUE: " + min);
        // System.out.println("MIN_VALUE - 1: " + (min - 1));
        // 
        // int maxInt = Integer.MAX_VALUE;
        // System.out.println("MAX_VALUE: " + maxInt);
        // System.out.println("MAX_VALUE + 1: " + (maxInt + 1));
        // 
        // int overflow = maxInt * 2;
        // System.out.println("MAX_VALUE * 2: " + overflow);
        
        // Task 3: Test floating-point edge cases
        // System.out.println("\n=== Floating-Point Edge Cases ===");
        // double inf = Double.POSITIVE_INFINITY;
        // double negInf = Double.NEGATIVE_INFINITY;
        // double nan = Double.NaN;
        // 
        // System.out.println("Infinity + 1: " + (inf + 1));
        // System.out.println("Infinity - Infinity: " + (inf - inf));
        // System.out.println("Infinity * 0: " + (inf * 0));
        // System.out.println("NaN + 5: " + (nan + 5));
        // System.out.println("NaN == NaN: " + (nan == nan));
        // System.out.println("Double.isNaN(NaN): " + Double.isNaN(nan));
        
        // Task 4: Test modulo edge cases
        // System.out.println("\n=== Modulo Edge Cases ===");
        // try {
        //     int modZero = 10 % 0;
        // } catch (ArithmeticException e) {
        //     System.out.println("Modulo by zero: " + e.getMessage());
        // }
        // 
        // System.out.println("10 % 3: " + (10 % 3));
        // System.out.println("-10 % 3: " + (-10 % 3));
        // System.out.println("10 % -3: " + (10 % -3));
        // System.out.println("-10 % -3: " + (-10 % -3));
        
        // Task 5: Test absurd arithmetic combinations
        // System.out.println("\n=== Absurd Arithmetic Combinations ===");
        // double absurd1 = 0.0 / 0.0;
        // System.out.println("0.0 / 0.0: " + absurd1);
        // System.out.println("Is NaN: " + Double.isNaN(absurd1));
        // 
        // double absurd2 = Double.POSITIVE_INFINITY / Double.POSITIVE_INFINITY;
        // System.out.println("∞ / ∞: " + absurd2);
        // 
        // double absurd3 = Math.sqrt(-1);
        // System.out.println("√(-1): " + absurd3);
        // 
        // double absurd4 = Math.log(-1);
        // System.out.println("ln(-1): " + absurd4);
        
        // Task 6: Test precision issues with floating-point
        // System.out.println("\n=== Floating-Point Precision Issues ===");
        // double a = 0.1;
        // double b = 0.2;
        // double c = 0.3;
        // 
        // System.out.println("0.1 + 0.2: " + (a + b));
        // System.out.println("0.1 + 0.2 == 0.3: " + ((a + b) == c));
        // System.out.println("0.1 + 0.2 - 0.3: " + ((a + b) - c));
        // 
        // float f1 = 0.1f;
        // float f2 = 0.2f;
        // float f3 = 0.3f;
        // System.out.println("float: 0.1 + 0.2: " + (f1 + f2));
        // System.out.println("float: 0.1 + 0.2 == 0.3: " + ((f1 + f2) == f3));
        
        // Task 7: Test boundary conditions
        // System.out.println("\n=== Boundary Conditions ===");
        // byte maxByte = Byte.MAX_VALUE;
        // byte minByte = Byte.MIN_VALUE;
        // 
        // System.out.println("Byte.MAX_VALUE: " + maxByte);
        // System.out.println("Byte.MAX_VALUE + 1: " + (byte)(maxByte + 1));
        // System.out.println("Byte.MIN_VALUE: " + minByte);
        // System.out.println("Byte.MIN_VALUE - 1: " + (byte)(minByte - 1));
        // 
        // short maxShort = Short.MAX_VALUE;
        // short minShort = Short.MIN_VALUE;
        // 
        // System.out.println("Short.MAX_VALUE: " + maxShort);
        // System.out.println("Short.MAX_VALUE + 1: " + (short)(maxShort + 1));
        
        // Task 8: Test arithmetic with different data types
        // System.out.println("\n=== Mixed Data Type Arithmetic ===");
        // int intVal = 10;
        // double doubleVal = 3.5;
        // float floatVal = 2.5f;
        // long longVal = 100L;
        // 
        // System.out.println("int + double: " + (intVal + doubleVal));
        // System.out.println("int + float: " + (intVal + floatVal));
        // System.out.println("int + long: " + (intVal + longVal));
        // System.out.println("double + float: " + (doubleVal + floatVal));
        // 
        // // Test type promotion
        // byte b1 = 10, b2 = 20;
        // int result = b1 + b2; // byte + byte = int
        // System.out.println("byte + byte = int: " + result);
        
        // Task 9: Create absurd mathematical operations
        // System.out.println("\n=== Absurd Mathematical Operations ===");
        // double absurd5 = Math.pow(0, 0);
        // System.out.println("0^0: " + absurd5);
        // 
        // double absurd6 = Math.pow(0, -1);
        // System.out.println("0^(-1): " + absurd6);
        // 
        // double absurd7 = Math.log(0);
        // System.out.println("ln(0): " + absurd7);
        // 
        // double absurd8 = Math.atan2(0, 0);
        // System.out.println("atan2(0, 0): " + absurd8);
        
        // Task 10: Test arithmetic with special values
        // System.out.println("\n=== Special Values Arithmetic ===");
        // double special1 = Double.MAX_VALUE + Double.MAX_VALUE;
        // System.out.println("MAX_VALUE + MAX_VALUE: " + special1);
        // 
        // double special2 = Double.MIN_VALUE / 2;
        // System.out.println("MIN_VALUE / 2: " + special2);
        // 
        // double special3 = Double.MAX_VALUE * 2;
        // System.out.println("MAX_VALUE * 2: " + special3);
        // 
        // // Test with epsilon (smallest difference between two floating-point numbers)
        // double epsilon = Math.ulp(1.0);
        // System.out.println("Epsilon (ulp of 1.0): " + epsilon);
        // System.out.println("1.0 + epsilon: " + (1.0 + epsilon));
        // System.out.println("1.0 + epsilon/2: " + (1.0 + epsilon/2));
    }
}