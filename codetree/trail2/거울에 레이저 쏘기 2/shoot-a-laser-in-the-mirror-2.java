import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[][] grid = new char[n][n];
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            for (int j = 0; j < n; j++) {
                grid[i][j] = s.charAt(j);
            }
        }
        int startNum = sc.nextInt();

        int[] start = getStart(startNum, n);

        int row = start[0];
        int col = start[1];
        int dir = start[2];


        // 0: 위, 1: 오른쪽, 2: 아래, 3: 왼쪽
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        int count = 0;

        int[] slashTurn = {1, 0, 3, 2};
        int[] backslashTurn = {3, 2, 1, 0};

        while(inArea(row, col, n)){
            if(grid[row][col] == '/'){
                dir = slashTurn[dir];
            }else{
                dir = backslashTurn[dir];
            }

            row += dr[dir];
            col += dc[dir];
            count++;
        }

        System.out.println(count);
        
    }

    private static int[] getStart(int startNum, int n) {
        int row;
        int col;
        int dir;

        if (startNum <= n) {                 // 위쪽
            row = 0;
            col = startNum - 1;
            dir = 2;                         // 아래
        } else if (startNum <= 2 * n) {      // 오른쪽
            row = startNum - n - 1;
            col = n - 1;
            dir = 3;                         // 왼쪽
        } else if (startNum <= 3 * n) {      // 아래쪽
            row = n - 1;
            col = 3 * n - startNum;
            dir = 0;                         // 위
        } else {                             // 왼쪽
            row = 4 * n - startNum;
            col = 0;
            dir = 1;                         // 오른쪽
        }

        return new int[] {row, col, dir};
    }

    private static boolean inArea(int row, int col, int n){
        return row >= 0 && col >= 0 && row < n && col < n;
    }
}