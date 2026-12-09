import java.util.*;


public class quickSort {

    static int partition(int[] a , int low , int high) {
        int pivot = a[high];
        int i=low-1;

        for(int j=low;j<high;j++) {
            if(a[j] <= pivot) {
                i++;
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
        }
        int t = a[i+1];
        a[i+1] = a[high];
        a[high] = t;
        return i+1;
    }

    static void quickSort(int[] a , int low , int high) {
        if(low<high) {
            int partitionIndex = partition(a, low,high);
            quickSort(a,low,partitionIndex-1);
            quickSort(a,partitionIndex+1,high);
        }
    }
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];

        for(int i=0; i<n; i++) {
          a[i] = s.nextInt();
        }

        quickSort(a, 0, n-1);

        for(int i=0; i<n; i++) {
          System.out.print(a[i]+" ");
        }

        s.close();

    }
}