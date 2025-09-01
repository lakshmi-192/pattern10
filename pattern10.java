import java.util.*;

public class pattern10 {
    public static void printPattern(int n) {
        int i, j;
       for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }


    public static void main(String args[]) {
        int n = 5;
        printPattern(n);
    }
}


