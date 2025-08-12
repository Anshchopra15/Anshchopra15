import java.util.*;
public class arrayutility {
    public static int[] arrayinput() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size Of An Array :- ");
        int size = sc.nextInt();
      int[] arr = new int[size];
        int i = 0;
        while(i<size){
            System.out.println("Enter Element Number " + (i+1) + ":- ");
            arr[i] = sc.nextInt();
            i++;
        }
        return arr;
    }
}
