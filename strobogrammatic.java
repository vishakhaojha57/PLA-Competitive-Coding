import java.util.*;
public class strobogrammatic{
  public static void main(String args[]) {
    Scanner sc= new Scanner(System.in);
    String s = sc.nextLine();
    int n = s.length();

    HashMap<Character,Character> mp = new HashMap<>();
    mp.put('1' , '1');
    mp.put('0' , '0');
    mp.put('8' , '8');
    mp.put('6' , '9');
    mp.put('9' , '6');

    int l = 0;
    int r = n-1;

    while(l<=r) {
      if(!mp.containsKey(s.charAt(l))) {
        System.out.print("Not Strobogrammatic");
      }
      if(mp.get(s.charAt(l)) != s.charAt(r)) {
        System.out.print("Not Strobogrammatic");
      }
      l++;
      r--;
    }
    
    System.out.print("Strobogrammatic");
    sc.close();
    
  }
}