package javastuff;

public class Main {

    public static boolean isPrime(int x) {
        if(x<4) {
            return true;
        }
        int count=2;
        while(count*count<=x) {
            if(x%count==0) {
                return false;
            }
            count++;
        }
        return true;
    }

    public static void main(String[] args) {
        int count=500;
        int lastPrimeFound=1;
        while(true) {
            if(isPrime(count)) {
                if(lastPrimeFound+2==count) {
                    System.out.println("the pair is " + lastPrimeFound + " " + count);
                    break;
                }
                lastPrimeFound=count;
            }
            count++;
        }
    }
}
