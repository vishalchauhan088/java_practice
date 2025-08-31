/*
Show usage of 'this' keyword in constructor and method.
*/

public class ThisKeywordUsage {
    int x;

    public ThisKeywordUsage(int x) {
        this.x = x;
    }

    public void printX() {
        System.out.println("x: " + this.x);
    }

    public static void main(String[] args) {
        ThisKeywordUsage obj = new ThisKeywordUsage(77);
        obj.printX();
    }
}