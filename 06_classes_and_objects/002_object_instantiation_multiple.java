/*
Create multiple objects and show independent field values.
*/

public class ObjectInstantiationMultiple {
    int value;

    public static void main(String[] args) {
        ObjectInstantiationMultiple obj1 = new ObjectInstantiationMultiple();
        ObjectInstantiationMultiple obj2 = new ObjectInstantiationMultiple();
        obj1.value = 5;
        obj2.value = 10;
        System.out.println("obj1.value: " + obj1.value);
        System.out.println("obj2.value: " + obj2.value);
    }
}