import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // 오른쪽 → 위쪽 → 왼쪽 → 아래쪽
        // 오: 0, 위: 1, 왼: 2, 아래: 3
        int[] dr = {0,-1,0,1};
        int[] dc = {1,0,-1,0};
        int dir = 0;

        int center = n / 2;
        int nr = center;
        int nc = center; 
        int num = 1;
        int move = 1;

        int[][] grid = new int[n][n];
        grid[nr][nc] = num;

        while(num < n*n){
            for(int i=0; i<2; i++){
                for(int j=0; j<move && num < n*n ; j++){
                    nr += dr[dir];
                    nc += dc[dir];

                    grid[nr][nc] = ++num;
                }
                dir = (dir+1)%4;
            }

            move++;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}