import java.util.*;
public class binary_pelindrome{
  public static void main(String args[]) {
    Scanner sc= new Scanner(System.in);
    int n = sc.nextInt();

    int rev = 0;
    int org = n;

    while(n!=0) {
       rev <<=1;
       rev|=(n&1);
       n>>=1;
    }

    if(rev==org) {
      System.out.print("YES");
    }else{
      System.out.print("No");
    }

    sc.close();
  }
}
