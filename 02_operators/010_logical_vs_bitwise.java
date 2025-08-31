/*
TASK: Learn and practice logical vs bitwise operators in Java

LEARNING OBJECTIVES:
- Understand the difference between logical (&&, ||) and bitwise (&, |) operators
- Learn about short-circuit evaluation
- Practice with boolean expressions
- Understand when to use each type of operator

EXERCISES TO COMPLETE:
1. Experiment with different boolean combinations
2. Test short-circuit behavior
3. Compare results of logical vs bitwise operations
4. Create complex boolean expressions
5. Test with null values and exceptions

HINT: Logical operators use short-circuit evaluation, bitwise operators don't!
*/

public class LogicalVsBitwise {
    public static void main(String[] args) {
        // Basic comparison of logical vs bitwise operators
        System.out.println("=== Logical vs Bitwise Operators ===");
        boolean a = true, b = false;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a & b = " + (a & b));   // Bitwise AND
        System.out.println("a | b = " + (a | b));   // Bitwise OR
        System.out.println("a ^ b = " + (a ^ b));   // Bitwise XOR
        System.out.println("a && b = " + (a && b)); // Logical AND
        System.out.println("a || b = " + (a || b)); // Logical OR
        
        // TODO: YOUR TURN! Add your own experiments below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Try different boolean combinations
        // boolean x = true, y = true, z = false;
        // System.out.println("x = " + x + ", y = " + y + ", z = " + z);
        // System.out.println("x & y & z = " + (x & y & z));
        // System.out.println("x && y && z = " + (x && y && z));
        
        // Task 2: Test short-circuit behavior
        // System.out.println("\n=== Short-Circuit Test ===");
        // boolean result1 = false && someMethod(); // Won't call someMethod()
        // boolean result2 = false & someMethod();  // Will call someMethod()
        // System.out.println("result1: " + result1);
        // System.out.println("result2: " + result2);
        
        // Task 3: Compare complex expressions
        // boolean p = true, q = false, r = true;
        // System.out.println("\n=== Complex Expressions ===");
        // System.out.println("(p & q) | r = " + ((p & q) | r));
        // System.out.println("(p && q) || r = " + ((p && q) || r));
        
        // Task 4: Test with different combinations
        // System.out.println("\n=== More Combinations ===");
        // System.out.println("true & true = " + (true & true));
        // System.out.println("true && true = " + (true && true));
        // System.out.println("false | false = " + (false | false));
        // System.out.println("false || false = " + (false || false));
        
        // Task 5: Create a method to demonstrate short-circuit
        // System.out.println("\n=== Short-Circuit Demonstration ===");
        // testShortCircuit();
        
        // Task 6: Test XOR behavior
        // System.out.println("\n=== XOR Behavior ===");
        // System.out.println("true ^ true = " + (true ^ true));
        // System.out.println("true ^ false = " + (true ^ false));
        // System.out.println("false ^ false = " + (false ^ false));
    }
    
    // Helper method to demonstrate short-circuit evaluation
    // public static boolean someMethod() {
    //     System.out.println("someMethod() called!");
    //     return true;
    // }
    
    // public static void testShortCircuit() {
    //     System.out.println("Testing short-circuit with true || someMethod():");
    //     boolean result = true || someMethod(); // someMethod() won't be called
    //     System.out.println("Result: " + result);
    //     
    //     System.out.println("Testing without short-circuit with true | someMethod():");
    //     boolean result2 = true | someMethod(); // someMethod() will be called
    //     System.out.println("Result: " + result2);
    // }
}