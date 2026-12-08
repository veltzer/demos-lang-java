package javastuff;

public class Maze {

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
    public Maze(int ifx, int ify) {
        sizeX=maze[0].length;
        sizeY=maze.length;
        fx=ifx;
        fy=ify;
        path=new int[sizeX*sizeY][2];
        pathPos=0;
    }

    void printPath() {
        for(int i=pathPos-1;i>=0;i--) {
            System.out.println("x,y is "+path[i][0]+" "+path[i][1]);
        }
    }

    void addToPath(int x, int y) {
        path[pathPos][0]=x;
        path[pathPos][1]=y;
        pathPos++;
    }

    boolean checkAndAddToPath(int gx, int gy) {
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
        if (solve(gx,gy)) {
            addToPath(gx, gy);
            return true;
        }
        return false;
    }

    boolean solve(int sx, int sy) {
        /* Did we reach the destination? */
        if(sx==fx && sy==fy) {
            return true;
        }
        if(checkAndAddToPath(sx+1, sy)) {
            return true;
        }
        if(checkAndAddToPath(sx-1, sy)) {
            return true;
        }
        if(checkAndAddToPath(sx, sy+1)) {
            return true;
        }
        if(checkAndAddToPath(sx, sy-1)) {
            return true;
        }
        maze[sy][sx]=' ';
        return false;
    }

    public static void main(String[] args) {
        Maze m = new Maze(23, 11);
        if(!m.solve(1, 1)) {
            System.out.println("Cant solve");
        } else {
            m.printPath();
        }
    }
}
