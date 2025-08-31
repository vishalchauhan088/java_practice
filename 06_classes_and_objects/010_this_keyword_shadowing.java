/*
Show variable shadowing and use of 'this' to resolve.
*/

public class ThisKeywordShadowing {
    int x = 5;

    public void setX(int x) {
        this.x = x;
    }

    public static void main(String[] args) {
        ThisKeywordShadowing obj = new ThisKeywordShadowing();
        obj.setX(99);
        System.out.println("x: " + obj.x);
    }
}