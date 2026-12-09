import java.util.Scanner;

public class maxProductOfSubarray {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];

        for(int i=0; i<n; i++) {
          a[i] = s.nextInt();
        }

        int max=a[0];
        int min=a[0];
        int m=a[0];

        for(int i=1; i<n; i++) {
          if(a[i] == 0) {
            max = 0;
            min = 0;
          }
          else if(a[i] > 0) {
            max = Math.max(a[i] , a[i]*max);
            min = Math.min(a[i] , a[i]*min);
          }
          else if(a[i] < 0) {
            int temp = max;
            max = Math.max(a[i] , a[i]*min);
            min = Math.min(a[i] , a[i]*temp);
          }
          m = Math.max(m, max);
          
        }

        System.out.print(m);
        s.close();
    }

    }
    

