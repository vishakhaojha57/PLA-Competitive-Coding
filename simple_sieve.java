
import java.util.*;
public class simple_sieve {
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      boolean arr[] = new boolean[n+1];

      for(int i=2; i<n; i++) {
        arr[i] = true;
      }

      // cancle
      for(int i=2; i*i<n; i++) {
        for(int j=i*i; j<n; j+=i) {
            arr[j] = false;
        }
      }

      // ClassNotFoundException
      int cnt = 0;
      for(int i=2; i<n; i++) {
        if(arr[i]) {
          cnt++;
        }
      }

      System.out.println(cnt);
      sc.close();
      
    }
}