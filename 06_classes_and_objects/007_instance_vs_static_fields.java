/*
Show difference between instance and static fields.
*/

public class InstanceVsStaticFields {
    int instanceVar;
    static int staticVar;

    public static void main(String[] args) {
        InstanceVsStaticFields obj1 = new InstanceVsStaticFields();
        InstanceVsStaticFields obj2 = new InstanceVsStaticFields();
        obj1.instanceVar = 1;
        obj2.instanceVar = 2;
        obj1.staticVar = 10;
        obj2.staticVar = 20;
        System.out.println("obj1: " + obj1.instanceVar + ", " + obj1.staticVar);
        System.out.println("obj2: " + obj2.instanceVar + ", " + obj2.staticVar);
    }
}