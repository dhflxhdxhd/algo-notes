
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[10001];
        int maxNum = 10000;

        for (int i = 0; i < n; i++) {
            int pos = sc.nextInt();
            char c = sc.next().charAt(0);

            if(c == 'G'){
                arr[pos] = 1;
            }else if(c == 'H'){
                arr[pos] = 2;
            }
        }

        int maxScore = 0;
        for(int i=0; i<= maxNum - k ; i++){
            int score = 0;
            for(int j=i; j<= i+k ; j++){
                score += arr[j];
            }
            maxScore = Math.max(maxScore, score);
        }

        System.out.println(maxScore);

    }
}


