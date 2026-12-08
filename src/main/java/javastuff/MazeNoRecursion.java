package javastuff;

public class MazeNoRecursion {

    private static char[][] maze = {
            {' ', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*'},
            {'*', ' ', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*'},
            {'*', ' ', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*'},
            {'*', ' ', '*', '*', '*', '*', '*', ' ', ' ', ' ', ' ', '*', '*', '*', '*', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*'},
            {'*', ' ', ' ', ' ', ' ', '*', '*', ' ', '*', '*', ' ', ' ', ' ', ' ', '*', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*'},
            {'*', ' ', '*', '*', ' ', ' ', ' ', ' ', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*'},
            {'*', ' ', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*', '*', ' ', '*', '*', '*', ' ', ' ', ' ', ' ', ' ', '*', '*', '*'},
            {'*', ' ', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*', '*', ' ', ' ', '*', '*', ' ', '*', '*', '*', ' ', '*', '*', '*'},
            {'*', ' ', '*', '*', '*', '*', '*', ' ', ' ', ' ', '*', '*', '*', '*', ' ', ' ', ' ', ' ', '*', '*', '*', ' ', ' ', ' ', '*'},
            {'*', '*', '*', '*', '*', '*', '*', '*', '*', ' ', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', ' ', '*'},
            {'*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', ' ', '*'},
            {'*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', '*', ' ', '*'}
    };
    int sizeX;
    int sizeY;
    int fx;
    int fy;
    int pathPos;
    int[][] path;
    public MazeNoRecursion(int ifx, int ify) {
        sizeX=maze[0].length;
        sizeY=maze.length;
        fx=ifx;
        fy=ify;
        path=new int[sizeX*sizeY][2];
        pathPos=0;
    }

    void printPath() {
        for(int i=0;i<pathPos;i++) {
            System.out.println("x,y is "+path[i][0]+" "+path[i][1]);
        }
        /*
        for(int i=pathPos-1;i>=0;i--) {
            System.out.print("("+path[i][0]+","+path[i][1]+") ");
        }
        */
        System.out.println();
    }

    void addToPath(int x, int y) {
        path[pathPos][0]=x;
        path[pathPos][1]=y;
        pathPos++;
    }

    boolean goTo(int gx, int gy) {
        /* check if:
            gx, gy are still on the grid -> done
            gx, gy is not a wall -> done
            gx, gy were not visited -> done
            if all is well, visit gx,gy -> done
            add to path
            and call solve recursively
         */
        if(gx<0 || gx>=sizeX || gy<0 || gy>=sizeY) {
            return false;
        }
        if(maze[gy][gx]=='*') {
            return false;
        }
        if(maze[gy][gx]=='v') {
            return false;
        }
        maze[gy][gx]='v';
        addToPath(gx, gy);
        return true;
    }

    boolean solve(int sx, int sy) {
        addToPath(sx, sy);
        while(sx!=fx || sy!=fy) {
            // System.out.println("sx is "+sx+", and sy is "+sy);
            // printPath();
            if(goTo(sx+1, sy)) {
                sx++;
                continue;
            }
            if(goTo(sx-1,sy)) {
                sx--;
                continue;
            }
            if(goTo(sx, sy-1)) {
                sy--;
                continue;
            }
            if(goTo(sx, sy+1)) {
                sy++;
                continue;
            }
            if(pathPos==0) {
                return false;
            } else {
                pathPos--;
                sx = path[pathPos][0];
                sy = path[pathPos][1];
            }
        }
        return true;
    }

    public static void main(String[] args) {
        MazeNoRecursion m = new MazeNoRecursion(23, 11);
        if(!m.solve(1, 1)) {
            System.out.println("Cant solve");
        } else {
            m.printPath();
        }
    }
}
