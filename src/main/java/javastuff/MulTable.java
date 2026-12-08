package javastuff;

public class MulTable {
    public static void main(String[] args) {
        int max=10;
        int[][] mulTable=new int[max][max];
        for(int x=0;x<max;x++) {
            for (int y = 0; y < max; y++) {
                mulTable[x][y]=(x+1)*(y+1);
            }
        }
        for(int x=0;x<max;x++) {
            for (int y = 0; y<max; y++) {
                System.out.print(mulTable[x][y]);
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
