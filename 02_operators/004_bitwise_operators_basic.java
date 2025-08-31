/*
TASK: Learn and practice bitwise operators in Java

LEARNING OBJECTIVES:
- Understand bitwise AND (&), OR (|), XOR (^), NOT (~)
- Learn about left shift (<<), right shift (>>), unsigned right shift (>>>)
- Practice with binary number manipulation
- Understand how bitwise operations work at the bit level

EXERCISES TO COMPLETE:
1. Experiment with different numbers and bitwise operations
2. Understand binary representation of numbers
3. Practice with shift operations
4. Create bit manipulation patterns
5. Test edge cases with negative numbers

HINT: Bitwise operators work on individual bits of numbers!
*/

public class BitwiseOperatorsBasic {
    public static void main(String[] args) {
        // Basic bitwise operations
        System.out.println("=== Basic Bitwise Operations ===");
        int a = 5, b = 3;
        System.out.println("a = " + a + " (binary: " + Integer.toBinaryString(a) + ")");
        System.out.println("b = " + b + " (binary: " + Integer.toBinaryString(b) + ")");
        System.out.println("a & b = " + (a & b) + " (binary: " + Integer.toBinaryString(a & b) + ")");
        System.out.println("a | b = " + (a | b) + " (binary: " + Integer.toBinaryString(a | b) + ")");
        System.out.println("a ^ b = " + (a ^ b) + " (binary: " + Integer.toBinaryString(a ^ b) + ")");
        System.out.println("~a = " + (~a) + " (binary: " + Integer.toBinaryString(~a) + ")");
        System.out.println("a << 1 = " + (a << 1) + " (binary: " + Integer.toBinaryString(a << 1) + ")");
        System.out.println("a >> 1 = " + (a >> 1) + " (binary: " + Integer.toBinaryString(a >> 1) + ")");
        System.out.println("a >>> 1 = " + (a >>> 1) + " (binary: " + Integer.toBinaryString(a >>> 1) + ")");
        
        // TODO: YOUR TURN! Add your own bitwise experiments below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Try with different numbers
        // int x = 10, y = 6;
        // System.out.println("x = " + x + " (binary: " + Integer.toBinaryString(x) + ")");
        // System.out.println("y = " + y + " (binary: " + Integer.toBinaryString(y) + ")");
        // System.out.println("x & y = " + (x & y));
        // System.out.println("x | y = " + (x | y));
        // System.out.println("x ^ y = " + (x ^ y));
        
        // Task 2: Experiment with shift operations
        // int num = 8;
        // System.out.println("\n=== Shift Operations ===");
        // System.out.println("num = " + num + " (binary: " + Integer.toBinaryString(num) + ")");
        // System.out.println("num << 2 = " + (num << 2) + " (binary: " + Integer.toBinaryString(num << 2) + ")");
        // System.out.println("num >> 2 = " + (num >> 2) + " (binary: " + Integer.toBinaryString(num >> 2) + ")");
        // System.out.println("num >>> 2 = " + (num >>> 2) + " (binary: " + Integer.toBinaryString(num >>> 2) + ")");
        
        // Task 3: Test with negative numbers
        // int negative = -5;
        // System.out.println("\n=== Negative Numbers ===");
        // System.out.println("negative = " + negative + " (binary: " + Integer.toBinaryString(negative) + ")");
        // System.out.println("negative >> 1 = " + (negative >> 1));
        // System.out.println("negative >>> 1 = " + (negative >>> 1));
        
        // Task 4: Create bit manipulation patterns
        // System.out.println("\n=== Bit Manipulation Patterns ===");
        // int value = 42;
        // System.out.println("Original: " + value + " (binary: " + Integer.toBinaryString(value) + ")");
        // 
        // // Set bit at position 3 (0-indexed)
        // int setBit = value | (1 << 3);
        // System.out.println("Set bit 3: " + setBit + " (binary: " + Integer.toBinaryString(setBit) + ")");
        // 
        // // Clear bit at position 1
        // int clearBit = value & ~(1 << 1);
        // System.out.println("Clear bit 1: " + clearBit + " (binary: " + Integer.toBinaryString(clearBit) + ")");
        // 
        // // Toggle bit at position 2
        // int toggleBit = value ^ (1 << 2);
        // System.out.println("Toggle bit 2: " + toggleBit + " (binary: " + Integer.toBinaryString(toggleBit) + ")");
        
        // Task 5: Check if a number is even or odd using bitwise
        // System.out.println("\n=== Even/Odd Check ===");
        // int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};
        // for (int num : numbers) {
        //     boolean isEven = (num & 1) == 0;
        //     System.out.println(num + " is " + (isEven ? "even" : "odd"));
        // }
        
        // Task 6: Power of 2 check
        // System.out.println("\n=== Power of 2 Check ===");
        // int[] testNumbers = {1, 2, 3, 4, 8, 16, 32, 33};
        // for (int num : testNumbers) {
        //     boolean isPowerOf2 = num > 0 && (num & (num - 1)) == 0;
        //     System.out.println(num + " is " + (isPowerOf2 ? "" : "not ") + "a power of 2");
        // }
    }
}