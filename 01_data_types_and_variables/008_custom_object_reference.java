/*
Show null reference for custom object and method call.
*/

class MyObject {
    void show() {
        System.out.println("Show called");
    }
}

public class CustomObjectReference {
    public static void main(String[] args) {
        MyObject obj = null;
        try {
            obj.show();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException when calling method on null object");
        }
    }
}