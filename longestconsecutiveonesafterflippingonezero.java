import java.util.Scanner;

public class longestconsecutiveonesafterflippingonezero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int max = 0, cnt = 0, prevc = 0;
        
        for (int i = 0; i < s.length(); i++) {
          if (s.charAt(i) == '1') {
            cnt++;
          }
          else {
            max = Math.max(max, prevc + cnt + 1);
            prevc = cnt;
            cnt = 0;
        }

    }

    System.out.print(max);
    sc.close();
    
    }
    
}
