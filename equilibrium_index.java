import java.util.*;
public class equilibrium_index {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int totalSum = 0;
        int arr[] = new int[n+1];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }

        int left = 0;
        int right = 0;
        int ans = -1;

        for(int i = 0; i < n; i++) {

            if(i == 0) {
                left = 0;
                right = totalSum - arr[i];
            }
            else if(i == n-1) {
                left += arr[i-1];
                right = 0;
            }
            else {
                left += arr[i-1];
                right = totalSum - left - arr[i];
            }

            if(left == right) {
                ans = i;
                break;
            }
        }

        System.out.print(ans);
        sc.close();
    }
}

