/*
Print default values of instance variables for all primitive and reference types.
*/

public class DefaultValuesInstance {
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String str;

    public static void main(String[] args) {
        DefaultValuesInstance obj = new DefaultValuesInstance();
        System.out.println("byte: " + obj.b);
        System.out.println("short: " + obj.s);
        System.out.println("int: " + obj.i);
        System.out.println("long: " + obj.l);
        System.out.println("float: " + obj.f);
        System.out.println("double: " + obj.d);
        System.out.println("char: '" + obj.c + "'");
        System.out.println("boolean: " + obj.bool);
        System.out.println("String: " + obj.str);

        // Uncommenting below will cause compilation error
        // int localInt;
        // System.out.println(localInt);
    }
}