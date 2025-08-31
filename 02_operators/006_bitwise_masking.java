/*
Use bitwise AND to mask bits (extract lower 4 bits).
*/

public class BitwiseMasking {
    public static void main(String[] args) {
        int value = 0b10101101;
        int mask = 0b00001111;
        System.out.println("Lower 4 bits: " + (value & mask));
    }
}