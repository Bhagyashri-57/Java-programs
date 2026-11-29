
public class Main {

    static int N = 4;

    static int[][] maze = {
        {1, 0, 0, 0},
        {1, 1, 0, 1},
        {0, 1, 0, 0},
        {1, 1, 1, 1}
    };

    static int[][] solution = new int[N][N];

    static boolean solveMaze(int x, int y) {

        if (x < 0 || y < 0 || x >= N || y >= N
                || maze[x][y] == 0
                || solution[x][y] == 1) {
            return false;
        }

        solution[x][y] = 1;

        if (x == N - 1 && y == N - 1) {
            return true;
        }

        if (solveMaze(x + 1, y))
            return true;

        if (solveMaze(x, y + 1))
            return true;

        if (solveMaze(x - 1, y))
            return true;

        if (solveMaze(x, y - 1))
            return true;

        solution[x][y] = 0;

        return false;
    }

    public static void main(String[] args) {

        if (solveMaze(0, 0)) {

            System.out.println("Path Found:");

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    System.out.print(solution[i][j] + " ");
                }
                System.out.println();
            }

        } else {
            System.out.println("No Path Found");
        }
    }
}
