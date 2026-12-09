import java.util.*;
public class maxsumofHourGlass {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int r = s.nextInt();
        int c = s.nextInt();

        int[][] mat = new int[r][c];

        for(int i=0; i<r; i++) {
          for(int j=0; j<c; j++) {
            mat[i][j] = s.nextInt();
          }
        }

        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<r-2; i++) {
          for(int j=0; j<c-2; j++) {
            int sum = mat[i][j] + mat[i][j+1] + mat[i][j+2]
                    + mat[i+1][j+1]
                    + mat[i+2][j] + mat[i+2][j+1] + mat[i+2][j+2];

            maxSum = Math.max(maxSum, sum);
          }
        }

        System.out.print(maxSum);
        s.close();
    }

}

