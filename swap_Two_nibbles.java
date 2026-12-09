import java.util.*;

public class swap_Two_nibbles {

   static int swapNibbles(int n) {

        return ((n & 0x0F) << 4) |
               ((n & 0xF0) >> 4);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        
        int n = sc.nextInt();
        System.out.println(swapNibbles(n));
        sc.close();
        
    }

}