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

        int row = 0;
        int col = 0;
        int dir = 0;

        if (startNum <= n) {                 // 위쪽: 왼쪽에서 오른쪽
            row = 0;
            col = startNum - 1;
            dir = 2;                  // 아래
        } else if (startNum <= 2 * n) {      // 오른쪽: 위에서 아래
            row = startNum - n - 1;
            col = n - 1;
            dir = 3;                  // 왼쪽
        } else if (startNum <= 3 * n) {      // 아래쪽: 오른쪽에서 왼쪽
            row = n - 1;
            col = 3 * n - startNum;
            dir = 0;                  // 위
        } else {                      // 왼쪽: 아래에서 위
            row = 4 * n - startNum;
            col = 0;
            dir = 1;                  // 오른쪽
        }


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


    private static boolean inArea(int row, int col, int n){
        return row >= 0 && col >= 0 && row < n && col < n;
    }
}