package javastuff;

public class PassByReference {
    public static void printArray(int[] t) {
        for(int i=0;i<t.length;i++) {
            System.out.println("element "+i+" is "+t[i]);
        }
    }
    public static void doSomethingBadToMyArray(int[] t) {
        for(int i=0;i<t.length;i++) {
            t[i]=0;
        }
    }
    public static void main(String[] args) {
        int[] a=new int[3];
        a[0]=7;
        a[1]=-12;
        a[2]=16;
        printArray(a);
        doSomethingBadToMyArray(a);
        printArray(a);
    }
}
