import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[10001];
        int maxNum = 0;

        for (int i = 0; i < n; i++) {
            int pos = sc.nextInt();
            char c = sc.next().charAt(0);

            maxNum = Math.max(maxNum, pos);
            if(c == 'G'){
                arr[pos] = 1;
            }else if(c == 'H'){
                arr[pos] = 2;
            }
        }

        int maxScore = 0;
        for (int start = 0; start <= maxNum; start++) {
            int score = 0;
            int end = Math.min(10000, start + k);

            for (int pos = start; pos <= end; pos++) {
                score += arr[pos];
            }

            maxScore = Math.max(maxScore, score);
        }


        System.out.println(maxScore);

    }
}