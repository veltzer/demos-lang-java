package javastuff;

public class StaticClasses {
    static class A {
    }
    public static void main(String[] args) {
        /*
        StaticClasses foo=new StaticClasses();
        A a=foo.new A();
        A another_a=foo.new A();
        */
        A a=new A();
        A b=new A();
    }
}
