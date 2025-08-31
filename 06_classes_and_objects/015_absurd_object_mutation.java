/*
Absurd: Mutate object fields via multiple references.
Generalized concept: Objects are referenced, so changes via one reference affect all.
*/

public class AbsurdObjectMutation {
    int value = 10;

    public static void main(String[] args) {
        AbsurdObjectMutation obj1 = new AbsurdObjectMutation();
        AbsurdObjectMutation obj2 = obj1;
        obj2.value = 99;
        System.out.println("obj1.value: " + obj1.value);
    }
}