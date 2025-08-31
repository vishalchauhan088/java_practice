/*
Absurd: Create objects using anonymous class and double brace initialization.
Generalized concept: Anonymous classes and double brace initialization are creative ways to instantiate objects.
*/

import java.util.ArrayList;

public class AbsurdObjectCreationPatterns {
    public static void main(String[] args) {
        Object obj = new Object() {
            @Override
            public String toString() {
                return "Anonymous object";
            }
        };
        System.out.println(obj);

        ArrayList<Integer> list = new ArrayList<Integer>() {{
            add(1);
            add(2);
        }};
        System.out.println("Double brace list: " + list);
    }
}