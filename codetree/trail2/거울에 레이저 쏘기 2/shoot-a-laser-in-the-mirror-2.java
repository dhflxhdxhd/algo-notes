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

        // 시작 번호를 시작 좌표와 진행 방향으로 변환
        int[] start = getStart(startNum, n);
        int row = start[0];
        int col = start[1];
        int dir = start[2];

        // dir: 0 위, 1 오른쪽, 2 아래, 3 왼쪽
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        // 거울에 따른 방향 전환표
        int[] slashTurn = {1, 0, 3, 2};
        int[] backslashTurn = {3, 2, 1, 0};

        int count = 0;

        // 격자 안에 있는 동안 거울에 반사되고 한 칸 이동
        while (inArea(row, col, n)) {
            if (grid[row][col] == '/') {
                dir = slashTurn[dir];
            } else {
                dir = backslashTurn[dir];
            }

            row += dr[dir];
            col += dc[dir];
            count++;
        }

        System.out.println(count);
    }

    // 시작 번호에 해당하는 첫 칸의 행, 열, 진행 방향을 반환
    private static int[] getStart(int startNum, int n) {
        int row;
        int col;
        int dir;

        if (startNum <= n) {                 // 위쪽: 왼쪽에서 오른쪽
            row = 0;
            col = startNum - 1;
            dir = 2;                         // 아래로 이동
        } else if (startNum <= 2 * n) {      // 오른쪽: 위에서 아래
            row = startNum - n - 1;
            col = n - 1;
            dir = 3;                         // 왼쪽으로 이동
        } else if (startNum <= 3 * n) {      // 아래쪽: 오른쪽에서 왼쪽
            row = n - 1;
            col = 3 * n - startNum;
            dir = 0;                         // 위로 이동
        } else {                             // 왼쪽: 아래에서 위
            row = 4 * n - startNum;
            col = 0;
            dir = 1;                         // 오른쪽으로 이동
        }

        return new int[] {row, col, dir};
    }

    // 현재 좌표가 격자 안에 있는지 확인
    private static boolean inArea(int row, int col, int n) {
        return row >= 0 && col >= 0 && row < n && col < n;
    }
}