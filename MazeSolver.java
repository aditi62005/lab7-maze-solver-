public class MazeSolver {
    private char[][] m;

    public MazeSolver(char[][] m) {
        this.m = m;
    }

    public void printMaze() {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("----------------------");
    }

    public boolean solve() {
        int r = -1, c = -1;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j] == 'S') {
                    r = i;
                    c = j;
                    break;
                }
            }
            if (r != -1) break;
        }
        if (r == -1) return false;
        return solve(r, c);
    }

    private boolean solve(int r, int c) {
        if (r < 0 || c < 0 || r >= m.length || c >= m[0].length) return false;
        char ch = m[r][c];
        if (ch == '#' || ch == '.') return false;
        if (ch == 'F') return true;

        boolean mark = (ch == ' ');
        if (mark) m[r][c] = '.';

        if (solve(r - 1, c)) return true;
        if (solve(r, c + 1)) return true;
        if (solve(r + 1, c)) return true;
        if (solve(r, c - 1)) return true;

        if (mark) m[r][c] = ' ';
        return false;
    }

    public static void main(String[] args) {
        char[][] m1 = {
            {'#',' ','#',' ','#',' ','#'},
            {'#','S',' ','#',' ',' ','#'},
            {'#',' ',' ','#',' ','#','#'},
            {'#',' ','#',' ',' ','#','#'},
            {'#',' ',' ',' ','#','F','#'},
            {'#',' ','#',' ','#',' ','#'},
            {'#',' ','#',' ','#',' ','#'}
        };

        char[][] m2 = {
            {'#',' ','#',' ','#',' ','#'},
            {'#','S',' ','#',' ',' ','#'},
            {'#',' ','#',' ','#',' ','#'},
            {'#',' ','#',' ','#',' ','#'},
            {'#',' ','#',' ','#','F','#'},
            {'#',' ','#',' ','#',' ','#'},
            {'#',' ','#',' ','#',' ','#'}
        };

        MazeSolver s1 = new MazeSolver(m1);
        System.out.println("Original Maze 1:");
        s1.printMaze();
        if (s1.solve()) System.out.println("Solution Found:");
        else System.out.println("No Solution Found:");
        s1.printMaze();

        MazeSolver s2 = new MazeSolver(m2);
        System.out.println("Original Maze 2:");
        s2.printMaze();
        if (s2.solve()) System.out.println("Solution Found:");
        else System.out.println("No Solution Found:");
        s2.printMaze();
    }
}
