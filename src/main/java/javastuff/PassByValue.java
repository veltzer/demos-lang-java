package javastuff;

public class PassByValue {
    public static void doSomethingBadToX(int x) {
        x=0;
    }
    public static void main(String[] args) {
        int x=7;
        System.out.println("x is "+x);
        doSomethingBadToX(x);
        System.out.println("x is "+x);
    }
}
