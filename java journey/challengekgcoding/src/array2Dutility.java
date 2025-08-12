import java.util.*;
public class array2Dutility {
    public static int[][] array2dinput() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows :- ");
        int a = sc.nextInt();
        System.out.println("Enter no. of columns :- ");
        int b = sc.nextInt();
        int[][] numarray = new int[a][b];
        int i = 0;
        while (i < a) {
            int j = 0;
            while (j < b) {
                System.out.println("Enter Number In Row " + (i + 1) + " Column " + (j + 1));
                numarray[i][j] = sc.nextInt();
                j++;
            }
            i++;
        }
        return numarray;
    }
}
